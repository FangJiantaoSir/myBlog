package cn.itFang.service.impl.login;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.CircleCaptcha;
import cn.itFang.service.login.ValidatorCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import vo.ValidateCodeVo;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class ValidatorCodeServiceImpl implements ValidatorCodeService {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public ValidateCodeVo getValidateCode() {
        CircleCaptcha circleCaptcha = CaptchaUtil.createCircleCaptcha(150, 50, 4, 2);
        String code = circleCaptcha.getCode();
        String imageBase = circleCaptcha.getImageBase64() ;

        String uuid = UUID.randomUUID().toString().replaceAll("-" , "");
        stringRedisTemplate.opsForValue().set("user:validate" + uuid,code, 5 , TimeUnit.MINUTES);

        return new ValidateCodeVo(uuid,"data:image/png;base64," +imageBase);
    }

    @Override
    public void deleteValidateCode(String key) {
        stringRedisTemplate.delete("user:validate" + key);
    }

}
