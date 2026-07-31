package common.exception;

import lombok.Getter;

@Getter
public class PermissionDeniedException extends RuntimeException {
    private final String permission;

    public PermissionDeniedException(String permission) {
        super("缺少权限:" + permission);
        this.permission = permission;
    }
}
