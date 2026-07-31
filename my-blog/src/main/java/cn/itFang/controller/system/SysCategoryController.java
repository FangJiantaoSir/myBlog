package cn.itFang.controller.system;

import cn.itFang.service.system.SysCategoryService;
import com.github.pagehelper.PageInfo;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import pojo.system.SysCategory;

@RestController
@RequestMapping("/api/admin/categories")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "SysCategoryController", description = "后台分类管理")
public class SysCategoryController {

    private final SysCategoryService sysCategoryService;

    /**
     * 分页获取分类列表（后台）
     * GET /api/admin/categories?page=1&size=10&keyword=&isPublished=
     */
    @GetMapping
    @Operation(summary = "分页获取分类列表")
    public Result getCategories(@RequestParam(value = "page", defaultValue = "1") Integer pageNum,
                               @RequestParam(value = "size", defaultValue = "10") Integer pageSize,
                               @RequestParam(required = false) String keyword,
                               @RequestParam(required = false) Integer isPublished) {
        PageInfo<SysCategory> pageInfo = sysCategoryService.findByPage(pageNum, pageSize, keyword, isPublished);
        return Result.build(pageInfo, ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取分类详情
     * GET /api/admin/categories/:id
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取分类详情")
    public Result getCategoryDetail(@PathVariable Long id) {
        SysCategory category = sysCategoryService.findById(id);
        if (category == null) {
            return Result.build(null, ResultCodeEnum.NOT_FOUND);
        }
        return Result.build(category, ResultCodeEnum.SUCCESS);
    }

    /**
     * 创建分类
     * POST /api/admin/categories
     */
    @PostMapping
    @Operation(summary = "创建分类")
    public Result createCategory(@RequestBody SysCategory sysCategory) {
        sysCategoryService.createCategory(sysCategory);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 更新分类
     * PUT /api/admin/categories/:id
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新分类")
    public Result updateCategory(@PathVariable Long id, @RequestBody SysCategory sysCategory) {
        sysCategory.setId(id);
        sysCategoryService.updateCategory(sysCategory);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 删除分类
     * DELETE /api/admin/categories/:id
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除分类")
    public Result deleteCategory(@PathVariable Long id) {
        sysCategoryService.deleteCategory(id);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
