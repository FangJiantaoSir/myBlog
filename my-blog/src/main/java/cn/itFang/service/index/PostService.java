package cn.itFang.service.index;

import com.github.pagehelper.PageInfo;
import pojo.system.SysPost;

import java.util.List;

public interface PostService {

    SysPost getPostDetail(Long id);

    /**
     * 前台：分页查询文章（可按关键词/分类/标签过滤）
     */
    PageInfo<SysPost> findByPage(Integer pageNum, Integer pageSize, String keyword, Long categoryId, Long tagId);

    List<SysPost> findFeatured();
}
