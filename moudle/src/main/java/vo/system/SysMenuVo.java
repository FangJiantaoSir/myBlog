package vo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import pojo.base.BaseEntity;

import java.util.ArrayList;
import java.util.List;

@Data
public class SysMenuVo extends BaseEntity {
        @Schema(description = "父菜单id , 0 为顶级菜单")
        private Long parentId;
        @Schema(description = "菜单名称")
        private String menuName;
        @Schema(description = "菜单类型，1：菜单 2：按钮 3：接口")
        private Integer menuType;
        @Schema(description = "权限标识")
        private String perms ;
        @Schema(description = "子节点")
        private List<SysMenuVo> children = new ArrayList<>();

}
