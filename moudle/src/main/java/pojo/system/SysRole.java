package pojo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import pojo.base.BaseEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "角色实体类")
public class SysRole extends BaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色编码")
    private String roleCode;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "状态（1：正常 0：停用）")
    private Integer status;
}
