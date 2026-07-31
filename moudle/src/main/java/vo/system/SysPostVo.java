package vo.system;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import pojo.base.BaseEntity;

import java.time.LocalDateTime;

@Data
@Schema(description = "文章分页VO")
public class SysPostVo extends BaseEntity {

    @Schema(description = "文章标题")
    private String title;

    @Schema(description = "文章摘要")
    private String summary;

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

}