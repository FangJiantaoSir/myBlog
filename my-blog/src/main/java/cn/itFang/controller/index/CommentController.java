package cn.itFang.controller.index;

import cn.itFang.service.index.CommentService;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pojo.system.SysComment;

@RestController
@RequestMapping("/api/comments")
@Tag(name = "CommentController", description = "前台评论接口")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    /**
     * 获取文章评论（含回复，树形结构）
     * GET /api/comments/post/{postId}
     */
    @GetMapping("/post/{postId}")
    @Operation(summary = "获取文章评论")
    public Result getCommentsByPostId(@PathVariable Long postId) {
        return Result.build(commentService.getCommentsByPostId(postId), ResultCodeEnum.SUCCESS);
    }

    /**
     * 发表评论（公开，提交后进入待审核状态）
     * POST /api/comments/post/{postId}
     */
    @PostMapping("/post/{postId}")
    @Operation(summary = "发表评论")
    public Result createComment(@PathVariable Long postId, @RequestBody SysComment sysComment) {
        commentService.createComment(postId, sysComment);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }
}
