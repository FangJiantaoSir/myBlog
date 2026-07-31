package cn.itFang.controller.index;

import cn.itFang.service.index.PostService;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;


@Tag(name = "PostController", description = "前台文章接口")
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Slf4j
public class PostController {
    private final PostService postService;

    /**
     * 获取文章分页列表（支持关键词/分类/标签过滤）
     * GET /api/posts?page=1&size=10&keyword=&categoryId=&tagId=
     */
    @GetMapping
    @Operation(summary = "获取文章分页列表")
    public Result getPosts(@RequestParam(value = "page", defaultValue = "1") Integer pageNum,
                           @RequestParam(value = "size", defaultValue = "10") Integer pageSize,
                           @RequestParam(required = false) String keyword,
                           @RequestParam(required = false) Long categoryId,
                           @RequestParam(required = false) Long tagId) {
        return Result.build(postService.findByPage(pageNum, pageSize, keyword, categoryId, tagId), ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取文章详情
     * GET /api/posts/:id
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取文章详情")
    public Result getPostDetail(@PathVariable Long id){
        return Result.build(postService.getPostDetail(id), ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取推荐文章
     * GET /api/posts/featured
     */
    @GetMapping("/featured")
    @Operation(summary = "获取推荐文章")
    public Result getFeaturedPosts() {
        return Result.build(postService.findFeatured(), ResultCodeEnum.SUCCESS);
    }
}
