package pojo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import pojo.base.BaseEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "标签实体类")
public class SysTag extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "标签名称")
    private String name;

    @Schema(description = "标签代码/英文别名(用于URL)")
    private String code;

    @Schema(description = "标签描述")
    private String description;

    @Schema(description = "标签颜色(十六进制)")
    private String color;

    @Schema(description = "标签图标")
    private String icon;

    @Schema(description = "标签封面图URL")
    private String coverImage;

    @Schema(description = "排序值(升序排列)")
    private Integer sort;

    @Schema(description = "关联文章数量")
    private Integer postCount;

    @Schema(description = "是否发布(0:否 1:是)")
    private Integer isPublished;
}
