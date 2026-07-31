package pojo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import pojo.base.BaseEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "分类实体类")
public class SysCategory extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "分类名称")
    private String name;

    @Schema(description = "分类代码/英文别名(用于URL)")
    private String code;

    @Schema(description = "分类描述")
    private String description;

    @Schema(description = "分类图标")
    private String icon;

    @Schema(description = "分类封面图URL")
    private String coverImage;

    @Schema(description = "排序值(升序排列)")
    private Integer sort;

    @Schema(description = "关联文章数量")
    private Integer postCount;

    @Schema(description = "是否发布(0:否 1:是)")
    private Integer isPublished;
}
