package vo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import pojo.system.SysRole;

import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "角色视图对象")
public class SysRoleVo extends SysRole {

    @Schema(description = "菜单名称列表")
    private List<String> menuNames = new ArrayList<>();
}
