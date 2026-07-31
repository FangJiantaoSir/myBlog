package vo.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import pojo.base.BaseEntity;
import pojo.system.SysComment;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "评论分页VO")
public class SysCommentVo extends SysComment {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "关联文章标题")
    private String postTitle;
}
