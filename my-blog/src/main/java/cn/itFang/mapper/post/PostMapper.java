package cn.itFang.mapper.post;

import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import pojo.system.SysPost;
import vo.system.SysPostVo;

import java.util.List;

@Mapper
public interface PostMapper {
    SysPost getPostDetail(Long id);

    List<SysPost> findByPage();

    List<SysPost> findFeatured();

    /**
     * 前台：分页查询文章（可按关键词/分类/标签过滤）
     */
    List<SysPost> findByCondition(@Param("keyword") String keyword,
                                  @Param("categoryId") Long categoryId,
                                  @Param("tagId") Long tagId);

    /**
     * 前台：已发布文章总数（用于站点统计）
     */
    long countPublished();

    /**
     * 前台：已发布文章累计浏览数
     */
    long sumViews();

    /**
     * 后台：草稿文章数（未发布）
     */
    long countDrafts();
}
