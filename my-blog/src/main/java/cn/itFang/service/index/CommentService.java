package cn.itFang.service.index;

import pojo.system.SysComment;

import java.util.List;
import java.util.Map;

public interface CommentService {

    /**
     * 前台：获取某篇文章的评论（树形结构，只返回已审核通过）
     */
    List<Map<String, Object>> getCommentsByPostId(Long postId);

    /**
     * 前台：发表评论（默认进入待审核状态 status=0）
     */
    void createComment(Long postId, SysComment sysComment);
}
