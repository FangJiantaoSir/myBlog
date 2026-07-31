package cn.itFang.util;
import cn.itFang.pojo.LoginUser;
import common.exception.PermissionDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component("permission")
public class PermissionHandler {

    /**
     * 给@PreAuthorize调用 判断是否拥有该权限
     * 无权限时抛出 PermissionDeniedException，具体权限标识只记录在服务端日志
     */
    public boolean hasPermission(String perm) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new PermissionDeniedException(perm);
        }
        Object principal = auth.getPrincipal();
        if (!(principal instanceof LoginUser loginUser)) {
            throw new PermissionDeniedException(perm);
        }
        if (loginUser.getPermissions() == null || !loginUser.getPermissions().contains(perm)) {
            throw new PermissionDeniedException(perm);
        }
        return true;
    }

    public boolean hasAnyPermission(String... perms) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new PermissionDeniedException(String.join(",", perms));
        }
        Object principal = auth.getPrincipal();
        if (!(principal instanceof LoginUser loginUser)) {
            throw new PermissionDeniedException(String.join(",", perms));
        }
        if (loginUser.getPermissions() == null) {
            throw new PermissionDeniedException(String.join(",", perms));
        }
        for (String p : perms) {
            if (loginUser.getPermissions().contains(p)) {
                return true;
            }
        }
        throw new PermissionDeniedException(String.join(",", perms));
    }
}