package cn.itFang.mapper.post;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import pojo.system.SysCategory;

import java.util.List;

@Mapper
public interface SysPostCategoryMapper {

    List<Long> findCategoryIdsByPostId(@Param("postId") Long postId);

    List<SysCategory> findCategoriesByPostId(@Param("postId") Long postId);

    void bindCategory(@Param("postId") Long postId, @Param("categoryId") Long categoryId);

    void unbindAllCategories(@Param("postId") Long postId);

    void deleteByPostId(@Param("postId") Long postId);
}
