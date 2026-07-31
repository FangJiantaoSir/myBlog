package cn.itFang.controller.system;

import cn.itFang.service.system.SysMenuService;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pojo.system.SysMenu;
import vo.system.SysMenuVo;

@RestController
@RequestMapping("/api/admin/menus")
public class SysMenuController {
    @Autowired
    private SysMenuService sysMenuService;

    /**
     * 获取树形菜单
     * GET /api/admin/menus
     */
    @GetMapping
    @Operation(summary = "获取树形菜单")
    public Result getTreeMenu(){
        return Result.build(sysMenuService.getMenuTree(), ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取菜单详情
     * GET /api/admin/menus/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取菜单详情")
    public Result getMenuDetail(@PathVariable Long id) {
        SysMenuVo menuVo = sysMenuService.getMenuInfoById(id);
        return Result.build(menuVo, ResultCodeEnum.SUCCESS);
    }

    /**
     * 创建菜单
     * POST /api/admin/menus
     */
    @PostMapping
    @Operation(summary = "创建菜单")
    public Result createMenu(@RequestBody SysMenu sysMenu) {
        sysMenuService.createMenu(sysMenu);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 更新菜单
     * PUT /api/admin/menus/{id}
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新菜单")
    public Result updateMenu(@PathVariable Long id, @RequestBody SysMenu sysMenu) {
        sysMenu.setId(id);
        sysMenuService.updateMenu(sysMenu);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 删除菜单
     * DELETE /api/admin/menus/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除菜单")
    public Result deleteMenu(@PathVariable Long id) {
        sysMenuService.deleteMenu(id);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
