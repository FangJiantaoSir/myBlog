package cn.itFang.controller.system;

import cn.itFang.service.system.SysCommentService;
import com.github.pagehelper.PageInfo;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import pojo.system.SysComment;
import vo.system.SysCommentVo;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/comments")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "SysCommentController", description = "后台评论管理")
public class SysCommentController {

    private final SysCommentService sysCommentService;

    /**
     * 分页获取评论列表（后台）
     * GET /api/admin/comments?page=1&size=10&keyword=&status=&postId=
     */
    @GetMapping
    @Operation(summary = "分页获取评论列表")
    public Result getComments(@RequestParam(value = "page", defaultValue = "1") Integer pageNum,
                              @RequestParam(value = "size", defaultValue = "10") Integer pageSize,
                              @RequestParam(required = false) String keyword,
                              @RequestParam(required = false) Integer status,
                              @RequestParam(required = false) Long postId) {
        PageInfo<SysCommentVo> pageInfo = sysCommentService.findByPage(pageNum, pageSize, keyword, status, postId);
        return Result.build(pageInfo, ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取评论详情
     * GET /api/admin/comments/:id
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取评论详情")
    public Result getCommentDetail(@PathVariable Long id) {
        SysComment comment = sysCommentService.findById(id);
        if (comment == null) {
            return Result.build(null, ResultCodeEnum.NOT_FOUND);
        }
        return Result.build(comment, ResultCodeEnum.SUCCESS);
    }

    /**
     * 创建评论
     * POST /api/admin/comments
     */
    @PostMapping
    @Operation(summary = "创建评论")
    public Result createComment(@RequestBody SysComment sysComment) {
        sysCommentService.createComment(sysComment);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 更新评论
     * PUT /api/admin/comments/:id
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新评论")
    public Result updateComment(@PathVariable Long id, @RequestBody SysComment sysComment) {
        sysComment.setId(id);
        sysCommentService.updateComment(sysComment);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 审核评论（通过/拒绝）
     * PUT /api/admin/comments/:id/status
     * body: { "status": 1 }  // 0:待审核 1:已通过 2:已拒绝
     */
    @PutMapping("/{id}/status")
    @Operation(summary = "审核评论")
    public Result updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        Integer status = body.get("status");
        sysCommentService.updateStatus(id, status);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 删除评论（软删除）
     * DELETE /api/admin/comments/:id
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除评论")
    public Result deleteComment(@PathVariable Long id) {
        sysCommentService.deleteById(id);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
