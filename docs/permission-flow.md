# 权限校验流程说明

本文档梳理本博客系统后端基于 Spring Security 的权限校验完整流程，帮助理解请求从发起到权限判断、异常处理的全链路。

---

## 一、整体流程概览

```
┌─────────────┐     ┌─────────────────────────────┐     ┌─────────────────────┐
│  前端请求    │ --> │  JwtAuthenticationTokenFilter │ --> │ SecurityFilterChain │
│  (携带Token) │     │     JWT 解析 + 设置认证信息     │     │   URL 权限 + 方法权限  │
└─────────────┘     └─────────────────────────────┘     └─────────────────────┘
                                                                   │
                                                                   ▼
                          ┌─────────────────────┐     ┌─────────────────────┐
                          │  Controller 方法     │ --> │  @PreAuthorize 表达式 │
                          │  (如 /api/admin/users)│     │ @permission.hasPermission(...) │
                          └─────────────────────┘     └─────────────────────┘
                                                                   │
                                                                   ▼
                          ┌─────────────────────┐     ┌─────────────────────┐
                          │ PermissionHandler   │ --> │  LoginUser.permissions │
                          │  校验权限集合         │     │  当前用户拥有的权限标识  │
                          └─────────────────────┘     └─────────────────────┘
                                                                   │
                                                                   ▼
                          ┌─────────────────────┐     ┌─────────────────────┐
                          │  有权限：正常执行业务  │     │  无权限：抛异常       │
                          │                     │     │ PermissionDeniedException │
                          └─────────────────────┘     └─────────────────────┘
                                                                   │
                                                                   ▼
                          ┌─────────────────────┐     ┌─────────────────────┐
                          │ GlobalExceptionHandler │ <-- │ AccessDeniedHandler (Security) │
                          │ 统一返回 40300        │     │ 兜底返回 40300       │
                          │ 不暴露具体权限标识      │     │ 不暴露具体权限标识    │
                          └─────────────────────┘     └─────────────────────┘
```

---

## 二、核心组件说明

### 1. SecurityConfig（安全配置入口）

**文件**：`Java/my-blog/src/main/java/cn/itFang/config/SecurityConfig.java`

作用：
- 配置哪些 URL 需要登录、哪些可以匿名访问
- 注册 JWT 认证过滤器
- 配置未登录处理器 `AuthenticationEntryPoint`
- 配置权限不足处理器 `AccessDeniedHandler`

关键配置：
```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers("/api/auth/login").permitAll()
    .requestMatchers("/api/auth/refresh").permitAll()
    .requestMatchers("/api/auth/getValidateCode").permitAll()
    .requestMatchers("/api/posts/**").permitAll()
    // ... 其他公开接口
    .anyRequest().authenticated()          // 其余接口必须登录
)
.exceptionHandling(exception -> exception
    .authenticationEntryPoint(authenticationEntryPoint())  // 未登录
    .accessDeniedHandler(accessDeniedHandler())            // 权限不足
);
```

> 当前项目使用 `@EnableMethodSecurity` + `@PreAuthorize` 做方法级权限控制，URL 层面仅要求"已登录"。

---

### 2. JwtAuthenticationTokenFilter（JWT 认证过滤器）

**文件**：`Java/my-blog/src/main/java/cn/itFang/filter/JwtAuthenticationTokenFilter.java`

执行时机：每个请求进入 Spring Security 过滤器链时。

处理逻辑：
1. 从请求头读取 `token` 或 `Authorization: Bearer xxx`
2. 解析 JWT，获取 `userId`
3. 从 Redis `login:{userId}` 读取 `LoginUser` 对象
4. 将用户信息封装成 `UsernamePasswordAuthenticationToken`
5. 存入 `SecurityContextHolder` 和 `SecurityContextRepository`

关键代码：
```java
UsernamePasswordAuthenticationToken authenticationToken =
    new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
SecurityContext context = SecurityContextHolder.createEmptyContext();
context.setAuthentication(authenticationToken);
SecurityContextHolder.setContext(context);
securityContextRepository.saveContext(context, request, response);
```

> 只有正确设置 `SecurityContext` 后，`@PreAuthorize` 才能获取到当前登录用户。

---

### 3. UserDetailsImpl（加载用户详情）

**文件**：`Java/my-blog/src/main/java/cn/itFang/service/impl/Token/UserDetailsImpl.java`

执行时机：用户登录认证时。

处理逻辑：
1. 根据用户名查询 `SysUser`
2. 根据用户 ID 查询角色 ID 列表
3. 根据角色 ID 列表查询权限标识（perms）集合
4. 封装为 `LoginUser(sysUser, permissions)`

```java
List<Long> roleId = sysUserRoleMapper.findRoleIdByUserId(sysUser.getId());
return new LoginUser(sysUser, sysRoleMenuMapper.findPermsByRoleId(roleId));
```

---

### 4. LoginUser（当前用户对象）

**文件**：`Java/my-blog/src/main/java/cn/itFang/pojo/LoginUser.java`

结构：
```java
public class LoginUser implements UserDetails {
    private SysUser sysUser;          // 用户基本信息
    private Set<String> permissions;  // 权限标识集合，如 system:user:add
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return permissions.stream()
            .map(SimpleGrantedAuthority::new)
            .collect(Collectors.toList());
    }
}
```

---

### 5. PermissionHandler（方法级权限校验）

**文件**：`Java/my-blog/src/main/java/cn/itFang/util/PermissionHandler.java`

被 `@PreAuthorize("@permission.hasPermission('xxx')")` 调用。

处理逻辑：
1. 从 `SecurityContextHolder` 获取当前认证信息
2. 取出 `LoginUser` 中的 `permissions` 集合
3. 判断是否包含目标权限
4. 不包含则抛出 `PermissionDeniedException`

> 具体缺失的权限标识只会记录到服务端日志，不会返回给前端。

---

### 6. PermissionUtil（代码手动校验）

**文件**：`Java/my-blog/src/main/java/cn/itFang/util/PermissionUtil.java`

如果不想用注解，可以在 Service / Controller 中手动调用：

```java
PermissionUtil.check("system:user:add");
```

处理逻辑与 `PermissionHandler` 一致。

---

## 三、权限校验详细流程

以 `POST /api/admin/users`（新增用户）为例：

| 步骤 | 组件 | 说明 |
|------|------|------|
| 1 | 前端 | 发送请求，Header 携带 `token` 或 `Authorization: Bearer xxx` |
| 2 | JwtAuthenticationTokenFilter | 解析 token，从 Redis 读取 `LoginUser`，设置 `SecurityContext` |
| 3 | SecurityFilterChain | URL 校验通过（该接口需登录，已登录） |
| 4 | SysUserController | 进入 `@PostMapping` 方法 |
| 5 | @PreAuthorize | Spring 调用 `@permission.hasPermission('system:user:add')` |
| 6 | PermissionHandler | 判断当前用户 `permissions` 是否包含 `system:user:add` |
| 7 | 有权限 | 执行 `sysUserService.createUser(dto)`，返回成功 |
| 8 | 无权限 | 抛出 `PermissionDeniedException('system:user:add')` |
| 9 | GlobalExceptionHandler | 捕获异常，记录日志，返回统一 40300 |
| 10 | 前端 | 收到 `{ code: 40300, message: "权限不足，禁止访问" }` |

---

## 四、异常处理链路

### 4.1 未登录访问受保护接口

```
SecurityFilterChain -> AuthenticationEntryPoint
-> 返回 { code: 40100, message: "未登录，请先登录" }
```

### 4.2 已登录但无方法权限

```
@PreAuthorize -> PermissionHandler -> PermissionDeniedException
-> GlobalExceptionHandler
-> 返回 { code: 40300, message: "权限不足，禁止访问" }

服务端日志：【权限不足】缺失权限标识：system:user:add
```

### 4.3 Spring Security 默认 AccessDeniedException 兜底

```
SecurityFilterChain -> AccessDeniedHandler
-> 返回 { code: 40300, message: "权限不足，禁止访问" }
```

> 两种异常处理最终给前端的响应一致，避免泄露具体权限信息。

---

## 五、使用方式示例

### 5.1 注解方式（推荐）

在 Controller 方法上添加：

```java
@PreAuthorize("@permission.hasPermission('system:user:add')")
public Result createUser(@RequestBody SysUserCreateDto dto) { ... }

@PreAuthorize("@permission.hasAnyPermission('system:user:add', 'system:user:edit')")
public Result batchOperate(...) { ... }
```

### 5.2 代码手动校验

```java
@Service
public class SysUserServiceImpl implements SysUserService {
    
    public void sensitiveOperation() {
        PermissionUtil.check("system:user:delete");
        // 执行业务
    }
}
```

---

## 六、涉及文件汇总

| 文件 | 作用 |
|------|------|
| `cn/itFang/config/SecurityConfig.java` | Security 核心配置、AccessDeniedHandler、AuthenticationEntryPoint |
| `cn/itFang/filter/JwtAuthenticationTokenFilter.java` | JWT 解析、设置 SecurityContext |
| `cn/itFang/service/impl/Token/UserDetailsImpl.java` | 登录时加载用户及权限 |
| `cn/itFang/pojo/LoginUser.java` | 封装当前用户和权限集合 |
| `cn/itFang/util/PermissionHandler.java` | 供 `@PreAuthorize` 调用的权限校验 |
| `cn/itFang/util/PermissionUtil.java` | 代码中手动校验权限 |
| `common/exception/PermissionDeniedException.java` | 自定义权限不足异常 |
| `common/exception/GlobalExceptionHandler.java` | 统一异常处理 |
| `cn/itFang/controller/system/SysUserController.java` | 使用 `@PreAuthorize` 的示例 Controller |

---

## 七、常见问题

### Q1：为什么 `@PreAuthorize` 不生效？

需要确保：
1. `SecurityConfig` 上加了 `@EnableMethodSecurity`
2. JWT 过滤器正确把 `UsernamePasswordAuthenticationToken` 的 `authorities` 传入
3. `LoginUser.getAuthorities()` 返回了正确的权限集合

### Q2：权限不足时为什么不是自定义异常？

如果直接访问了一个被 Spring Security URL 拦截的接口，会走 `AccessDeniedHandler`。
如果访问的是 `@PreAuthorize` 标注的方法，会走 `PermissionDeniedException` -> `GlobalExceptionHandler`。
两者最终返回给前端的结果一致。

### Q3：如何查看具体缺失了哪个权限？

查看服务端日志：
```text
【权限不足】缺失权限标识：system:user:add
```
前端不会显示该信息。
