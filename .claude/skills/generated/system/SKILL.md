---
name: system
description: "Skill for the System area of Java. 22 symbols across 17 files."
---

# System

22 symbols | 17 files | Cohesion: 100%

## When to Use

- Working with code in `my-blog/`
- Understanding how BaseEntity, SysRole, SysUser work
- Modifying system-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `my-blog/src/main/java/cn/itFang/mapper/SysUserRoleMapper.java` | findByKeyword, findRoleNamesByUserIds |
| `my-blog/src/main/java/cn/itFang/service/impl/system/SysUserServiceImpl.java` | findByPage, SysUserServiceImpl |
| `my-blog/src/main/java/cn/itFang/service/system/SysUserService.java` | findByPage, SysUserService |
| `my-blog/src/main/java/cn/itFang/service/impl/system/SysRoleServiceImpl.java` | findByPage, SysRoleServiceImpl |
| `my-blog/src/main/java/cn/itFang/service/system/SysRoleService.java` | findByPage, SysRoleService |
| `moudle/src/main/java/pojo/base/BaseEntity.java` | BaseEntity |
| `moudle/src/main/java/pojo/system/SysRole.java` | SysRole |
| `moudle/src/main/java/pojo/system/SysUser.java` | SysUser |
| `moudle/src/main/java/vo/system/SysMenuVo.java` | SysMenuVo |
| `moudle/src/main/java/vo/system/SysUserVo.java` | SysUserVo |

## Entry Points

Start here when exploring this area:

- **`BaseEntity`** (Class) — `moudle/src/main/java/pojo/base/BaseEntity.java:9`
- **`SysRole`** (Class) — `moudle/src/main/java/pojo/system/SysRole.java:9`
- **`SysUser`** (Class) — `moudle/src/main/java/pojo/system/SysUser.java:7`
- **`SysMenuVo`** (Class) — `moudle/src/main/java/vo/system/SysMenuVo.java:9`
- **`SysUserVo`** (Class) — `moudle/src/main/java/vo/system/SysUserVo.java:11`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `BaseEntity` | Class | `moudle/src/main/java/pojo/base/BaseEntity.java` | 9 |
| `SysRole` | Class | `moudle/src/main/java/pojo/system/SysRole.java` | 9 |
| `SysUser` | Class | `moudle/src/main/java/pojo/system/SysUser.java` | 7 |
| `SysMenuVo` | Class | `moudle/src/main/java/vo/system/SysMenuVo.java` | 9 |
| `SysUserVo` | Class | `moudle/src/main/java/vo/system/SysUserVo.java` | 11 |
| `SysRoleServiceImpl` | Class | `my-blog/src/main/java/cn/itFang/service/impl/system/SysRoleServiceImpl.java` | 10 |
| `SysUserServiceImpl` | Class | `my-blog/src/main/java/cn/itFang/service/impl/system/SysUserServiceImpl.java` | 15 |
| `SysRoleService` | Interface | `my-blog/src/main/java/cn/itFang/service/system/SysRoleService.java` | 4 |
| `SysUserService` | Interface | `my-blog/src/main/java/cn/itFang/service/system/SysUserService.java` | 5 |
| `findByPage` | Method | `my-blog/src/main/java/cn/itFang/controller/system/SysUserController.java` | 28 |
| `findByKeyword` | Method | `my-blog/src/main/java/cn/itFang/mapper/SysUserRoleMapper.java` | 12 |
| `findRoleNamesByUserIds` | Method | `my-blog/src/main/java/cn/itFang/mapper/SysUserRoleMapper.java` | 19 |
| `findByPage` | Method | `my-blog/src/main/java/cn/itFang/service/impl/system/SysUserServiceImpl.java` | 20 |
| `findByPage` | Method | `my-blog/src/main/java/cn/itFang/service/system/SysUserService.java` | 6 |
| `getTreeMenu` | Method | `my-blog/src/main/java/cn/itFang/controller/system/SysMenuController.java` | 17 |
| `selectAllMenu` | Method | `my-blog/src/main/java/cn/itFang/mapper/SysMenuMapper.java` | 9 |
| `getMenuTree` | Method | `my-blog/src/main/java/cn/itFang/service/SysMenuService.java` | 7 |
| `getMenuTree` | Method | `my-blog/src/main/java/cn/itFang/service/impl/system/SysMenuServiceImpl.java` | 21 |
| `getRoleList` | Method | `my-blog/src/main/java/cn/itFang/controller/system/SysRoleController.java` | 23 |
| `findByPage` | Method | `my-blog/src/main/java/cn/itFang/mapper/SysRoleMapper.java` | 13 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `GetTreeMenu → SelectAllMenu` | intra_community | 3 |
| `GetRoleList → FindByPage` | intra_community | 3 |
| `FindByPage → FindByKeyword` | intra_community | 3 |
| `FindByPage → FindRoleNamesByUserIds` | intra_community | 3 |

## How to Explore

1. `context({name: "BaseEntity"})` — see callers and callees
2. `query({query: "system"})` — find related execution flows
3. Read key files listed above for implementation details
