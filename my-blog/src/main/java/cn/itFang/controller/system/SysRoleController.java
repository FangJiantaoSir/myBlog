package cn.itFang.controller.system;

import cn.itFang.service.system.SysRoleService;
import com.github.pagehelper.PageInfo;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import pojo.system.SysRole;
import vo.system.SysRoleVo;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/roles")
@Slf4j
@RequiredArgsConstructor
public class SysRoleController {
    private final SysRoleService sysRoleService;

    /**
     * 获取角色列表
     * GET /api/admin/roles?keyword=
     */
    @GetMapping()
    @Operation(summary = "角色分页查询")
    public Result getRoleList(@RequestParam(value = "page", defaultValue = "1") Integer pageNum,
                              @RequestParam(value = "size", defaultValue = "10") Integer pageSize,
                              @RequestParam(required = false) String keyword){
        PageInfo<SysRoleVo> byPage = sysRoleService.findByPage(pageNum, pageSize, keyword);
        log.info("角色列表 {}" , byPage);
        return Result.build(byPage , ResultCodeEnum.SUCCESS);
    }

    @GetMapping("/all")
    @Operation(summary = "查询所有角色")
    public Result getAllRoles() {
        List<SysRole> list = sysRoleService.findAll();
        return Result.build(list, ResultCodeEnum.SUCCESS);
    }
    /**
     * 创建角色
     * POST /api/admin/roles
     */
    @PostMapping("")
    @Operation(summary = "创建角色")
    public Result createRole(@RequestBody SysRole sysRole) {
        sysRoleService.createRole(sysRole);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
    /**
     * 删除角色
     * DELETE /api/admin/roles/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除角色")
    public Result deleteRole(@PathVariable Long id) {
        sysRoleService.deleteRole(id);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 更新角色
     * PUT /api/admin/roles/{id}
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新角色")
    public Result updateRole(@PathVariable Long id, @RequestBody SysRole sysRole) {
        sysRole.setId(id) ;
        sysRoleService.updateRole(sysRole);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取角色已分配的菜单ID列表
     * GET /api/admin/roles/{id}/menus
     */
    @GetMapping("/{id}/menus")
    @Operation(summary = "获取角色菜单ID列表")
    public Result getRoleMenus(@PathVariable Long id) {
        List<Long> menuIds = sysRoleService.getRoleMenuIds(id);
        return Result.build(menuIds, ResultCodeEnum.SUCCESS);
    }

    /**
     * 分配角色菜单权限
     * PUT /api/admin/roles/{id}/menus
     * Body: { menuIds: [1, 2, 3] }
     */
    @PutMapping("/{id}/menus")
    @Operation(summary = "分配角色菜单权限")
    public Result assignRoleMenus(@PathVariable Long id, @RequestBody Map<String, List<Long>> body) {
        List<Long> menuIds = body.get("menuIds");
        sysRoleService.assignRoleMenus(id, menuIds);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
