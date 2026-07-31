package pojo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import pojo.base.BaseEntity;

import java.time.LocalDateTime;

@Data
@Schema(description = "文章实体类")
public class SysPost extends BaseEntity {

    @Schema(description = "文章标题")
    private String title;

    @Schema(description = "文章摘要")
    private String summary;

    @Schema(description = "正文HTML内容")
    private String content;

    @Schema(description = "封面图URL")
    private String coverImage;

    @Schema(description = "浏览数量")
    private Integer viewCount;

    @Schema(description = "评论数量")
    private Integer commentCount;

    @Schema(description = "点赞数量")
    private Integer likeCount;

    @Schema(description = "是否发布(0:草稿 1:已发布)")
    private Integer isPublished;

    @Schema(description = "是否推荐(0:否 1:是)")
    private Integer isFeatured;

    @Schema(description = "关联分类ID列表（非数据库字段）")
    private java.util.List<Long> categoryIds;

    @Schema(description = "关联标签ID列表（非数据库字段）")
    private java.util.List<Long> tagIds;

    @Schema(description = "关联分类对象列表（非数据库字段，前台展示用）")
    private java.util.List<SysCategory> categories;

    @Schema(description = "关联标签对象列表（非数据库字段，前台展示用）")
    private java.util.List<SysTag> tags;

}
