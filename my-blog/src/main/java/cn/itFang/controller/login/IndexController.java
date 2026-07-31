package cn.itFang.controller.login;

import cn.itFang.pojo.LoginUser;
import cn.itFang.service.login.AdminUserService;
import cn.itFang.service.login.ValidatorCodeService;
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
import io.jsonwebtoken.Claims;
import java.util.Map;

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
        log.info("用户登录，入参：{}",loginDto );
         adminUserService.checkCaptcha(loginDto) ;
        // ===== 【这里放你指定的两行Security认证代码】 =====
        try {
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(
                            loginDto.getUsername(),
                            loginDto.getPassword());

            Authentication authentication =
                    authenticationManager.authenticate(authToken);

            System.out.println("认证成功");

            LoginUser loginUser = (LoginUser) authentication.getPrincipal();

            Long userId = loginUser.getSysUser().getId();

            String accessToken = jwtUtil.createAccessToken(userId);

            String refreshToken = jwtUtil.createRefreshToken(userId);

            redisTemplate.opsForValue().set("login:" + userId, loginUser, 24, TimeUnit.HOURS);

            LoginVo vo = new LoginVo();
            vo.setToken(accessToken);
            vo.setRefresh_token(refreshToken);

            return Result.build(vo, ResultCodeEnum.SUCCESS);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @PostMapping("/refresh")
    @Operation(summary = "刷新Token", description = "使用refreshToken获取新的accessToken")
    public Result refreshToken(@RequestBody Map<String, String> body) {
        String refreshToken = body.get("refreshToken");
        if (refreshToken == null || refreshToken.isEmpty()) {
            return Result.build(null, ResultCodeEnum.NOT_LOGIN);
        }

        try {
            // 解析refreshToken
            Claims claims = jwtUtil.parseJWT(refreshToken);
            String userId = claims.getSubject();

            // 从Redis获取登录用户
            String redisKey = "login:" + userId;
            LoginUser loginUser = (LoginUser) redisTemplate.opsForValue().get(redisKey);
            if (loginUser == null) {
                return Result.build(null, ResultCodeEnum.NOT_LOGIN);
            }

            // 生成新的accessToken
            String newAccessToken = jwtUtil.createAccessToken(Long.valueOf(userId));
            String newRefreshToken = jwtUtil.createRefreshToken(Long.valueOf(userId));

            // 刷新Redis中的用户数据过期时间
            redisTemplate.opsForValue().set(redisKey, loginUser, 24, TimeUnit.HOURS);

            LoginVo vo = new LoginVo();
            vo.setToken(newAccessToken);
            vo.setRefresh_token(newRefreshToken);

            return Result.build(vo, ResultCodeEnum.SUCCESS);
        } catch (Exception e) {
            return Result.build(null, ResultCodeEnum.NOT_LOGIN);
        }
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
