package dto.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import pojo.system.SysUser;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "创建用户DTO")
public class SysUserCreateDto extends SysUser {

    @Schema(description = "角色ID列表")
    private List<Long> roleIds;
}
