package pojo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import pojo.base.BaseEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "评论实体类")
public class SysComment extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "关联文章ID")
    private Long postId;

    @Schema(description = "评论者昵称")
    private String author;

    @Schema(description = "评论者邮箱")
    private String email;

    @Schema(description = "评论内容")
    private String content;

    @Schema(description = "状态(0:待审核 1:已通过 2:已拒绝)")
    private Integer status;

    @Schema(description = "父评论ID(用于回复)")
    private Long parentId;
}
