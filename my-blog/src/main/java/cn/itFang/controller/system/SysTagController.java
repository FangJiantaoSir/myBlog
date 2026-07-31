package cn.itFang.controller.system;

import cn.itFang.service.system.SysTagService;
import com.github.pagehelper.PageInfo;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import pojo.system.SysTag;

@RestController
@RequestMapping("/api/admin/tags")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "SysTagController", description = "后台标签管理")
public class SysTagController {

    private final SysTagService sysTagService;

    /**
     * 分页获取标签列表（后台）
     * GET /api/admin/tags?page=1&size=10&keyword=&isPublished=
     */
    @GetMapping
    @Operation(summary = "分页获取标签列表")
    public Result getTags(@RequestParam(value = "page", defaultValue = "1") Integer pageNum,
                          @RequestParam(value = "size", defaultValue = "10") Integer pageSize,
                          @RequestParam(required = false) String keyword,
                          @RequestParam(required = false) Integer isPublished) {
        PageInfo<SysTag> pageInfo = sysTagService.findByPage(pageNum, pageSize, keyword, isPublished);
        return Result.build(pageInfo, ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取标签详情
     * GET /api/admin/tags/:id
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取标签详情")
    public Result getTagDetail(@PathVariable Long id) {
        SysTag tag = sysTagService.findById(id);
        if (tag == null) {
            return Result.build(null, ResultCodeEnum.NOT_FOUND);
        }
        return Result.build(tag, ResultCodeEnum.SUCCESS);
    }

    /**
     * 创建标签
     * POST /api/admin/tags
     */
    @PostMapping
    @Operation(summary = "创建标签")
    public Result createTag(@RequestBody SysTag sysTag) {
        sysTagService.createTag(sysTag);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 更新标签
     * PUT /api/admin/tags/:id
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新标签")
    public Result updateTag(@PathVariable Long id, @RequestBody SysTag sysTag) {
        sysTag.setId(id);
        sysTagService.updateTag(sysTag);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 删除标签
     * DELETE /api/admin/tags/:id
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除标签")
    public Result deleteTag(@PathVariable Long id) {
        sysTagService.deleteTag(id);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
