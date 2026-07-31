package cn.itFang.controller.index;

import cn.itFang.service.index.CategoryService;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
@Tag(name = "CategoryController", description = "前台分类接口")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * 获取分类列表（前台，只返回已发布的分类）
     * GET /api/categories
     */
    @GetMapping
    @Operation(summary = "获取分类列表")
    public Result getCategoryList() {
        return Result.build(categoryService.getCategoryList(), ResultCodeEnum.SUCCESS);
    }
}
