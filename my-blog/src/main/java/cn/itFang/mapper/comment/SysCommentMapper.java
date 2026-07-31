package cn.itFang.mapper.comment;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import pojo.system.SysComment;
import vo.system.SysCommentVo;

import java.util.List;

@Mapper
public interface SysCommentMapper {

    List<SysCommentVo> findByPage(@Param("keyword") String keyword,
                                   @Param("status") Integer status,
                                   @Param("postId") Long postId);

    SysComment findById(@Param("id") Long id);

    void insert(SysComment sysComment);

    int updateById(SysComment sysComment);

    void updateStatus(@Param("id") Long id, @Param("status") Integer status);

    void deleteById(@Param("id") Long id);

    /**
     * 前台：查询某篇文章下已通过的评论（含父评论及子回复，扁平返回由 Service 组装树形）
     */
    List<SysComment> findApprovedByPostId(@Param("postId") Long postId);

    /**
     * 已审核通过评论总数（站点统计用）
     */
    long countApproved();

    /**
     * 待审核评论数（仪表盘用）
     */
    long countPending();
}
