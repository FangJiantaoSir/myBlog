package cn.itFang.controller.system;

import cn.itFang.service.system.SysProfileService;
import cn.itFang.util.AuthContextUtil;
import common.Result;
import common.ResultCodeEnum;
import dto.system.SysUserDto;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vo.system.SysUserVo;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/profile")
@RequiredArgsConstructor
@Slf4j
public class SysProfileController {

    private final SysProfileService sysProfileService;

    @GetMapping
    @Operation(summary = "获取当前登录用户信息")
    public Result getProfile() {
        Long userId = AuthContextUtil.get().getId();
        SysUserVo profile = sysProfileService.getProfile(userId);
        log.info("当前登录用户信息 {}", profile);
        return Result.build(profile, ResultCodeEnum.SUCCESS);
    }

    @PutMapping
    @Operation(summary = "修改用户信息")
    public Result updateProfile(@RequestBody SysUserDto sysUserDto) {
        Long userId = AuthContextUtil.get().getId();
        sysProfileService.updateProfile(sysUserDto, userId);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    @PutMapping("/password")
    @Operation(summary = "修改当前登录用户密码")
    public Result updatePassword(@RequestBody Map<String, String> body) {
        Long userId = AuthContextUtil.get().getId();
        String oldPassword = body.get("oldPassword");
        String newPassword = body.get("newPassword");
        sysProfileService.updatePassword(userId, oldPassword, newPassword);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    @PostMapping("/avatar")
    @Operation(summary = "上传当前登录用户头像")
    public Result uploadAvatar(@RequestParam("file") MultipartFile file) {
        Long userId = AuthContextUtil.get().getId();
        String url = sysProfileService.uploadAvatar(userId, file);
        Map<String, String> data = new HashMap<>();
        data.put("url", url);
        return Result.build(data, ResultCodeEnum.SUCCESS);
    }
}
