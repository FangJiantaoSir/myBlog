package cn.itFang.controller;

import cn.itFang.pojo.LoginUser;
import cn.itFang.service.AdminUserService;
import cn.itFang.service.ValidatorCodeService;
import cn.itFang.util.JwtUtils;
import common.Result;
import common.ResultCodeEnum;
import dto.LoginDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import vo.LoginVo;
import vo.ValidateCodeVo;

import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "IndexController", description = "用户登录")
@Slf4j
@RequiredArgsConstructor
public class IndexController {

    private final AdminUserService adminUserService ;
    private final ValidatorCodeService validatorCodeService ;
    private final AuthenticationManager authenticationManager;
    private final RedisTemplate<String,Object> redisTemplate;
    private final JwtUtils jwtUtil ;

    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "根据用户名和密码登录系统")
    public Result login(@RequestBody LoginDto loginDto){
        log.info("用户登录，入参：{}",loginDto);
        adminUserService.checkCaptcha(loginDto) ;
        // ===== 【这里放你指定的两行Security认证代码】 =====
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());
        Authentication authentication = authenticationManager.authenticate(authToken);
        // 认证成功后获取用户、生成双token、存入redis、返回vo
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        Long userId = loginUser.getSysUser().getId();
        String accessToken = jwtUtil.createAccessToken(userId);
        String refreshToken = jwtUtil.createRefreshToken(userId);
        redisTemplate.opsForValue().set("login:" + userId, loginUser, 30, TimeUnit.MINUTES);
        redisTemplate.opsForValue().set("refresh:" + refreshToken, userId,7, TimeUnit.DAYS);

        LoginVo vo = new LoginVo();
        vo.setToken(accessToken);
        vo.setRefresh_token(refreshToken);

        return Result.build(vo , ResultCodeEnum.SUCCESS);
    }

    @GetMapping("/getValidateCode")
    @Operation(summary = "获取验证码")
    public Result<ValidateCodeVo> getValidateCode(){

        return Result.build(validatorCodeService.getValidateCode() , ResultCodeEnum.SUCCESS);
    }

    @DeleteMapping("/deleteValidateCode/{key}")
    @Operation(summary = "删除验证码")
    public Result deleteValidateCode(@PathVariable String key){
        validatorCodeService.deleteValidateCode(key);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

}
