package pojo.system;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class SysUserRole {

    private Integer userId;
    private Integer roleId;
}

