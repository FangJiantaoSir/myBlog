package cn.itFang.service.impl.system;

import cn.itFang.mapper.comment.SysCommentMapper;
import cn.itFang.service.system.SysCommentService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pojo.system.SysComment;
import vo.system.SysCommentVo;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SysCommentServiceImpl implements SysCommentService {

    private final SysCommentMapper sysCommentMapper;

    @Override
    @Cacheable(cacheNames = "comment:page", key = "#pageNum + '_' + #pageSize + '_' " +
            "+ (#keyword != null ? #keyword : '') + '_' " +
            "+ (#status != null ? #status : '') + '_' " +
            "+ (#postId != null ? #postId : '')")
    public PageInfo<SysCommentVo> findByPage(Integer pageNum, Integer pageSize, String keyword, Integer status, Long postId) {
        PageHelper.startPage(pageNum, pageSize);
        List<SysCommentVo> list = sysCommentMapper.findByPage(keyword, status, postId);
        log.info("评论分页查询结果: {}", list);
        return new PageInfo<>(list);
    }

    @Override
    public SysComment findById(Long id) {
        return sysCommentMapper.findById(id);
    }

    @Override
    @CacheEvict(value = {"comment:page", "comment:post"}, allEntries = true)
    public void createComment(SysComment sysComment) {
        if (sysComment.getPostId() == null) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (!StringUtils.hasText(sysComment.getAuthor())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (!StringUtils.hasText(sysComment.getContent())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (sysComment.getStatus() == null) {
            sysComment.setStatus(0);
        }
        sysCommentMapper.insert(sysComment);
        log.info("新增评论成功: {}", sysComment);
    }

    @Override
    @CacheEvict(value = {"comment:page", "comment:post"}, allEntries = true)
    public void updateComment(SysComment sysComment) {
        if (sysComment.getId() == null) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        int rows = sysCommentMapper.updateById(sysComment);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        log.info("修改评论成功: {}", sysComment);
    }

    @Override
    @CacheEvict(value = {"comment:page", "comment:post", "site:stats"}, allEntries = true)
    public void updateStatus(Long id, Integer status) {
        if (status == null || status < 0 || status > 2) {
            throw new BusinessException(ResultCodeEnum.PARAM_ERROR);
        }
        sysCommentMapper.updateStatus(id, status);
        log.info("更新评论状态成功, id={}, status={}", id, status);
    }

    @Override
    @CacheEvict(value = {"comment:page", "comment:post", "site:stats"}, allEntries = true)
    public void deleteById(Long id) {
        sysCommentMapper.deleteById(id);
        log.info("删除评论成功, id={}", id);
    }
}
