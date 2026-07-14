package vo;

import cloud.tianai.captcha.validator.common.model.dto.ImageCaptchaTrack;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "验证码vo")
public class ValidateCodeVo {
    @Schema(description = "验证码key")
    private String codeKey ;        // 验证码的key

    @Schema(description = "验证码value")
    private String codeValue ;      // 图片验证码对应的字符串数据

    public ValidateCodeVo(String uuid, String s) {
        this.codeKey = uuid;
        this.codeValue = s;
    }
}
