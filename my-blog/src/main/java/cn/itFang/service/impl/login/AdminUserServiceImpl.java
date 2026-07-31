package cn.itFang.service.impl.login;

import cn.hutool.core.util.StrUtil;
import cn.itFang.service.login.AdminUserService;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import dto.LoginDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Tag(name = "AdminUserService", description = "管理员登录")
@Slf4j
public class AdminUserServiceImpl implements AdminUserService {

    private final RedisTemplate<String,String> redisTemplate;

    @Override
    public void checkCaptcha(LoginDto loginDto) {
        String key = loginDto.getKey();
        String captcha = loginDto.getCaptcha();
        // 校验验证码
        String redisCode = redisTemplate.opsForValue().get("user:validate" + key);
        if (StrUtil.isEmpty(redisCode) || !StrUtil.equalsIgnoreCase(captcha, redisCode)) {
            redisTemplate.delete("user:validate" + key);
            throw new BusinessException(ResultCodeEnum.VALIDATECODE_ERROR);
        }
        redisTemplate.delete("user:validate" + key);
    }

}
