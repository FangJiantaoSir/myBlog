package dto.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "系统用户DTO类")
public class SysUserDto {
    @Schema(description = "头像")
    private String avatar;
    @Schema(description = "昵称")
    private String name;
    @Schema(description = "个人描述")
    private String description;
    @Schema(description = "手机号")
    private String phone;

}
