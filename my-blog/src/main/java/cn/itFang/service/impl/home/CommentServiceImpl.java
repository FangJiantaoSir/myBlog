package cn.itFang.service.impl.home;

import cn.itFang.mapper.comment.SysCommentMapper;
import cn.itFang.service.index.CommentService;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pojo.system.SysComment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class CommentServiceImpl implements CommentService {

    private final SysCommentMapper sysCommentMapper;

    @Override
    @Cacheable(cacheNames = "comment:post", key = "#postId")
    public List<Map<String, Object>> getCommentsByPostId(Long postId) {
        // 拉取该文章下所有已通过评论（扁平）
        List<SysComment> all = sysCommentMapper.findApprovedByPostId(postId);

        // 构建按 id 索引的节点 Map
        Map<Long, Map<String, Object>> nodeById = new HashMap<>();
        for (SysComment c : all) {
            Map<String, Object> node = new HashMap<>();
            node.put("id", c.getId());
            node.put("postId", c.getPostId());
            node.put("author", c.getAuthor());
            node.put("email", c.getEmail());
            node.put("content", c.getContent());
            node.put("parentId", c.getParentId());
            node.put("createTime", c.getCreateTime());
            node.put("replies", new ArrayList<Map<String, Object>>());
            nodeById.put(c.getId(), node);
        }

        // 组装两级树：顶级评论 + 直接回复列表
        List<Map<String, Object>> tree = new ArrayList<>();
        for (SysComment c : all) {
            Map<String, Object> node = nodeById.get(c.getId());
            if (c.getParentId() == null) {
                tree.add(node);
            } else {
                Map<String, Object> parent = nodeById.get(c.getParentId());
                if (parent != null) {
                    @SuppressWarnings("unchecked")
                    List<Map<String, Object>> replies = (List<Map<String, Object>>) parent.get("replies");
                    replies.add(node);
                } else {
                    // 父评论缺失，作为顶级展示
                    tree.add(node);
                }
            }
        }
        return tree;
    }

    @Override
    @CacheEvict(value = {"comment:page", "site:stats"}, allEntries = true)
    public void createComment(Long postId, SysComment sysComment) {
        if (postId == null) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (!StringUtils.hasText(sysComment.getAuthor())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (!StringUtils.hasText(sysComment.getContent())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        sysComment.setPostId(postId);
        // 前台发表一律进入待审核（status=0），后台通过后才 status=1 计入统计并展示给前台
        sysComment.setStatus(0);
        if (sysComment.getParentId() != null && sysComment.getParentId() <= 0) {
            sysComment.setParentId(null);
        }
        sysCommentMapper.insert(sysComment);
        // 手动清理该文章下的前台评论缓存（@CacheEvict allEntries 无法按 postId 精确清，这里清理单 postId key）
        // 由于 status=0 不会出现在前台展示列表，前台缓存可以不变，但为保持一致性
        // 当该评论被审核通过时 updateStatus 方法已经会全量清 comment:post，这里不需要额外处理
        log.info("前台新评论提交, postId={}, author={}, status=0(待审核)", postId, sysComment.getAuthor());
    }
}
