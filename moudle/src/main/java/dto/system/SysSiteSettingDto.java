package dto.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "站点设置传输对象")
public class SysSiteSettingDto{

    @Schema(description = "网站名称")
    private String title;

    @Schema(description = "网站副标题")
    private String subtitle;

    @Schema(description = "网站描述")
    private String description;

    @Schema(description = "站长名称")
    private String author;

    @Schema(description = "站长邮箱")
    private String email;

    @Schema(description = "GitHub地址")
    private String github;

    @Schema(description = "站长头像")
    private String avatar;

    @Schema(description = "备案号")
    private String icp;

    @Schema(description = "建站年份")
    private Integer since;

}
