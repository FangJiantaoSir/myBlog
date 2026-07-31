package pojo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import pojo.base.BaseEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "菜单实体类")
public class SysMenu extends BaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "父菜单id , 0 为顶级菜单")
    private Long parentId;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "菜单类型，1：菜单 2：按钮 3：接口")
    private Integer menuType;

    @Schema(description = "权限标识")
    private String perms;
}
