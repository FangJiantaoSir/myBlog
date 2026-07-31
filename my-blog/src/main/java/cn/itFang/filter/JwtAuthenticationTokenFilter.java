package cn.itFang.filter;
import cn.itFang.pojo.LoginUser;
import cn.itFang.util.AuthContextUtil;
import cn.itFang.util.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import io.jsonwebtoken.Claims;
import pojo.system.SysUser;

import java.io.IOException;
import java.util.Objects;
@RequiredArgsConstructor
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationTokenFilter.class);

    private final JwtUtils jwtUtils;
    private final RedisTemplate<String, Object> redisTemplate;
    private final SecurityContextRepository securityContextRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

       try { // 1. 获取请求头中的token
           String token = request.getHeader("token");
           String authHeader = request.getHeader("Authorization");
           log.debug("请求地址：{}", request.getRequestURI());
           log.debug("token头：{}", token);
           log.debug("Authorization头：{}", authHeader);

           if (!StringUtils.hasText(token)) {
               if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
                   token = authHeader.substring(7);
               }
           }

           if (!StringUtils.hasText(token)) {
               // 无token直接放行，交给security判断是否需要登录
               log.info(">>> 无有效token，放行给Security判断");
               filterChain.doFilter(request, response);
               return;
           }
           String tokenPreview = token.substring(0, Math.min(30, token.length())) + "...";
           log.debug(">>> 提取到token：{}", tokenPreview);

           // 2. 解析token，获取userId
           String userId;
           try {
               Claims claims = jwtUtils.parseJWT(token);
               userId = claims.getSubject();
               log.debug(">>> 解析token成功，userId={}", userId);
           } catch (Exception e) {
               // token过期/篡改，直接放行，后续security抛出未登录
               log.warn(">>> token解析失败: {}", e.getMessage());
               filterChain.doFilter(request, response);
               return;
           }

           // 3. 根据userId从Redis查询登录用户信息
           String redisKey = "login:" + userId;
           LoginUser loginUser = (LoginUser) redisTemplate.opsForValue().get(redisKey);
           if (Objects.isNull(loginUser)) {
               log.info(">>> Redis中未找到用户: {}", redisKey);
               filterChain.doFilter(request, response);
               return;
           }
           log.debug(">>> Redis中找到用户，设置SecurityContext");
           // ========== 新增：存入AuthContextUtil ThreadLocal ==========
           SysUser sysUser = loginUser.getSysUser();
           AuthContextUtil.set(sysUser);

           // 4. 封装认证对象，存入Security上下文（必须传入权限集合，@PreAuthorize才生效）
           UsernamePasswordAuthenticationToken authenticationToken =
                   new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
           SecurityContext context = SecurityContextHolder.createEmptyContext();
           context.setAuthentication(authenticationToken);
           SecurityContextHolder.setContext(context);
           // 关键：保存到 SecurityContextRepository，确保后续 AuthorizationFilter 能读取到
           securityContextRepository.saveContext(context, request, response);
           log.debug(">>> SecurityContext已设置并保存到Repository");

           // 5. 放行请求
           filterChain.doFilter(request, response);
       }finally {
           // ========== 关键：请求结束强制清空ThreadLocal ==========
           AuthContextUtil.remove();
       }
    }
}