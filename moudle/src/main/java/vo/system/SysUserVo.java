package vo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import pojo.base.BaseEntity;

import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "系统用户VO类")
public class SysUserVo  extends BaseEntity {
    /**
     * 用户角色所需字段
     */
    @Schema(description = "用户名")
    private String username;
    @Schema(description = "昵称")
    private String name;
    @Schema(description = "手机号")
    private String phone;
    @Schema(description = "状态（1：正常 0：停用）")
    private Integer status;
    @Schema(description = "角色")
    private List<String> roleNames;

    //创建/更新用户时需要用到的
    @Schema(description = "角色ID列表")
    private List<Long> roleIds;
    @Schema(description = "头像")
    private String avatar;
    @Schema(description = "描述")
    private String description;
}
