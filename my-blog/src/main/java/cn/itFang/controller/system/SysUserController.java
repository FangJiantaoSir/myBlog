package cn.itFang.controller.system;

import cn.itFang.service.system.SysUserService;
import com.github.pagehelper.PageInfo;
import common.Result;
import common.ResultCodeEnum;
import dto.system.SysUserCreateDto;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vo.system.SysUserVo;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@Slf4j
public class SysUserController {

    private final SysUserService sysUserService;

    @GetMapping
    @Operation(summary = "用户分页查询")
    public Result findByPage(
            @RequestParam(value = "page", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {

        PageInfo<SysUserVo> byPage = sysUserService.findByPage(pageNum, pageSize, keyword);
        log.info("用户列表 {}", byPage);

        return Result.build(byPage, ResultCodeEnum.SUCCESS);
    }

    @PostMapping
    @Operation(summary = "新增用户")
    @PreAuthorize("@permission.hasPermission('system:user:add')")
    public Result createUser(@RequestBody SysUserCreateDto dto) {
        sysUserService.createUser(dto);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 更新用户
     * @PUT /api/admin/users/:id
     * @Body: { username, name, phone, roleIds, status }
     */
    @PutMapping("/{id}")
    @Operation(summary = "编辑用户")
    @PreAuthorize("@permission.hasPermission('system:user:edit')")
    public Result updateUser(@PathVariable Long id, @RequestBody SysUserVo sysUserVo) {
        sysUserVo.setId(id);
        sysUserService.updateUser(sysUserVo);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
    /**
     * 删除用户
     * DELETE /api/admin/users/:id
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户")
    @PreAuthorize("@permission.hasPermission('system:user:remove')")
    public Result deleteUser(@PathVariable Long id) {
        sysUserService.deleteUser(id);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 更新用户状态
     * PUT /api/admin/users/:id/status
     * Body: { status }
     */
    @PutMapping("/{id}/status")
    @Operation(summary = "更新用户状态")
    @PreAuthorize("@permission.hasPermission('system:user:edit')")
    public Result updateUserStatus(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        Integer status = body.get("status");
        sysUserService.updateUserStatus(id, status);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

}
