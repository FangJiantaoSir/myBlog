package cn.itFang.mapper.post;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import pojo.system.SysPost;
import vo.system.SysPostVo;

import java.util.List;

@Mapper
public interface SysPostMapper {
    List<SysPostVo> findByPage(@Param("keyword") String keyword,
                               @Param("isFeatured") Integer isFeatured,
                               @Param("isPublished") Integer isPublished,
                               @Param("orderBy") String orderBy);

    SysPost findById(@Param("id") Long id);

    void updateByIdForPublish(@Param("id") Integer id , @Param("isPublished") Integer isPublished);

    void updateByIdForFeatured(@Param("id") Integer id, @Param("isFeatured") Integer isFeatured);

    void createPost(SysPost sysPost);

    void deletePost(Integer id);

    void updatePost(@Param("id") Integer id, @Param("sysPost") SysPost sysPost);
}
