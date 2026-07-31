package cn.itFang.util;

import common.exception.PermissionDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collection;

/**
 * 权限校验工具类
 */
public class PermissionUtil {

    /**
     * 校验当前用户是否拥有指定权限
     * 无权限时抛出 PermissionDeniedException，具体权限标识只记录在服务端日志
     */
    public static void check(String permission) {
        if (!hasPermission(permission)) {
            throw new PermissionDeniedException(permission);
        }
    }

    /**
     * 判断当前用户是否拥有指定权限
     */
    public static boolean hasPermission(String permission) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        if (authorities == null) {
            return false;
        }
        return authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(permission::equals);
    }
}
