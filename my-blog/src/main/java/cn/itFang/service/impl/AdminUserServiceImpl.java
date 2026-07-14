package cn.itFang.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.itFang.mapper.UserMapper;
import cn.itFang.service.AdminUserService;
import com.alibaba.fastjson2.JSON;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import common.exception.GlobalExceptionHandler;
import dto.LoginDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pojo.system.SysUser;
import vo.LoginVo;


@Service
@RequiredArgsConstructor
@Tag(name = "AdminUserService", description = "管理员登录")
@Slf4j
public class AdminUserServiceImpl implements AdminUserService {

    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper ;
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

    public LoginVo login(LoginDto loginDto) {
        //TODO
        // 登录成功下发 AccessToken + RefreshToken
        // 请求携带 Token 自动鉴权，自动注入登录用户
        // 基于角色 / 权限字符串接口访问控制（@PreAuthorize）
        // Token 过期处理、刷新 Token 接口
        // 退出登录（Token 加入黑名单）
        // 未登录、权限不足、token 非法统一 JSON 返回
        // 放行登录、验证码接口，其余接口需要认证
        return null;
    }


}
