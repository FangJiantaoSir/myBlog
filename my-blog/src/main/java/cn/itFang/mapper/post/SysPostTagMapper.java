package cn.itFang.mapper.post;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import pojo.system.SysTag;

import java.util.List;

@Mapper
public interface SysPostTagMapper {

    List<Long> findTagIdsByPostId(@Param("postId") Long postId);

    List<SysTag> findTagsByPostId(@Param("postId") Long postId);

    void bindTag(@Param("postId") Long postId, @Param("tagId") Long tagId);

    void unbindAllTags(@Param("postId") Long postId);

    void deleteByPostId(@Param("postId") Long postId);
}
