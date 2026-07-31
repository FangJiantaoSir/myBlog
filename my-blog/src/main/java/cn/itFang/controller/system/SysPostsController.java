package cn.itFang.controller.system;

import cn.itFang.service.system.SysPostsService;
import com.github.pagehelper.PageInfo;
import common.Result;
import common.ResultCodeEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import pojo.system.SysPost;
import vo.system.SysPostVo;
import vo.system.SysRoleVo;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/posts")
@RequiredArgsConstructor
@Slf4j
public class SysPostsController {

    private final SysPostsService sysPostsService;
    // ==================== 后台接口 ====================
    /**
     * 获取全部文章（后台，含未发布）
     * GET /api/admin/posts?page=1&size=10&keyword=&isPublished=&isFeatured=&orderBy=
     */
    @GetMapping
    public Result getPosts(@RequestParam(value = "page", defaultValue = "1") Integer pageNum,
                           @RequestParam(value = "size", defaultValue = "10") Integer pageSize,
                           @RequestParam(required = false) String keyword,
                           @RequestParam(required = false) Integer isPublished,
                           @RequestParam(required = false) Integer isFeatured,
                           @RequestParam(required = false) String orderBy) {
        PageInfo<SysPostVo> byPage = sysPostsService.findByPage(pageNum, pageSize, keyword, isPublished, isFeatured, orderBy);
        log.info("文章列表 {}", byPage);
        return Result.build(byPage, ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取文章详情（后台）
     * GET /api/admin/posts/:id
     */
    @GetMapping("/{id}")
    public Result getPostDetail(@PathVariable Long id) {
        SysPost post = sysPostsService.findById(id);
        if (post == null) {
            return Result.build(null, ResultCodeEnum.NOT_FOUND);
        }
        return Result.build(post, ResultCodeEnum.SUCCESS);
    }

    /**
     * 创建文章
     * POST /api/admin/posts
     */
    @PostMapping
    public Result createPost(@RequestBody SysPost sysPost) {
        sysPostsService.createPost(sysPost);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
    /**
     * 更新文章
     * PUT /api/admin/posts/:id
    */
    @PutMapping("/{id}")
    public Result updatePost(@PathVariable Integer id, @RequestBody SysPost sysPost) {
        sysPostsService.updatePost(id, sysPost);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

    /**
     * 删除文章
     * DELETE /api/admin/posts/:id
     */
    @DeleteMapping("/{id}")
    public Result deletePost(@PathVariable Integer id) {
        sysPostsService.deletePost(id);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }
    /**
     * 发布/下架文章
     * PUT /api/admin/posts/:id/publish
     */
    @PutMapping("/{id}/publish")
    public Result publishPost(@PathVariable Integer id ,@RequestBody Map<String, Integer> body) {
        Integer isPublished = body.get("isPublished");
        sysPostsService.updateByIdForPublish(id , isPublished);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;
    }

    /**
     * 推荐/取消推荐文章
     * PUT /api/admin/posts/:id/featured
     */
    @PutMapping("/{id}/featured")
    public Result featuredPost(@PathVariable Integer id ,@RequestBody Map<String, Integer> body) {
        Integer isFeatured = body.get("isFeatured");
        sysPostsService.updateByIdForFeatured(id , isFeatured);
        return Result.build(null , ResultCodeEnum.SUCCESS) ;

    }
}
