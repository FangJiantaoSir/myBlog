package cn.itFang.filter;

import cn.itFang.pojo.LoginUser;
import cn.itFang.util.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import io.jsonwebtoken.Claims;
import java.io.IOException;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. 获取请求头中的token
        String token = request.getHeader("token");
        if (!StringUtils.hasText(token)) {
            // 无token直接放行，交给security判断是否需要登录
            filterChain.doFilter(request, response);
            return;
        }

        // 2. 解析token，获取userId
        String userId;
        try {
            Claims claims = jwtUtils.parseJWT(token);
            userId = claims.getSubject();
        } catch (Exception e) {
            // token过期/篡改，直接放行，后续security抛出未登录
            filterChain.doFilter(request, response);
            return;
        }

        // 3. 根据userId从Redis查询登录用户信息
        String redisKey = "login:" + userId;
        LoginUser loginUser = (LoginUser) redisTemplate.opsForValue().get(redisKey);
        if (Objects.isNull(loginUser)) {
            filterChain.doFilter(request, response);
            return;
        }

        // 4. 封装认证对象，存入Security上下文（必须传入权限集合，@PreAuthorize才生效）
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);

        // 5. 放行请求
        filterChain.doFilter(request, response);
    }
}