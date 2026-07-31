package cn.itFang.service.impl.system;

import cn.itFang.mapper.post.SysPostCategoryMapper;
import cn.itFang.mapper.post.SysPostMapper;
import cn.itFang.mapper.post.SysPostTagMapper;
import cn.itFang.service.system.SysPostsService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import pojo.system.SysPost;
import vo.system.SysPostVo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Slf4j
public class SysPostsServiceImpl implements SysPostsService {
    @Autowired
    private SysPostMapper sysPostMapper;
    @Autowired
    private SysPostCategoryMapper sysPostCategoryMapper;
    @Autowired
    private SysPostTagMapper sysPostTagMapper;

    // 白名单：允许的排序字段
    private static final Set<String> ALLOWED_ORDER_FIELDS = new HashSet<>(Arrays.asList(
            "id", "view_count", "comment_count", "like_count", "create_time", "update_time",
            "title", "is_published", "is_featured"
    ));

    @Override
    public SysPost findById(Long id) {
        SysPost post = sysPostMapper.findById(id);
        if (post != null) {
            post.setCategoryIds(sysPostCategoryMapper.findCategoryIdsByPostId(id));
            post.setTagIds(sysPostTagMapper.findTagIdsByPostId(id));
        }
        return post;
    }

    @Override
    @CacheEvict(value = {"post:page", "posts", "site:stats"}, allEntries = true)
    @Transactional(rollbackFor = Exception.class)
    public void createPost(SysPost sysPost) {
        if(!StringUtils.hasText(sysPost.getTitle())){
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if(!StringUtils.hasText(sysPost.getSummary())){
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        sysPostMapper.createPost(sysPost);
        // 绑定分类
        bindCategories(sysPost.getId(), sysPost.getCategoryIds());
        // 绑定标签
        bindTags(sysPost.getId(), sysPost.getTagIds());
    }

    @Override
    @CacheEvict(value = {"post:page", "posts", "site:stats"}, allEntries = true)
    @Transactional(rollbackFor = Exception.class)
    public void deletePost(Integer id) {
        Long postId = id.longValue();
        sysPostCategoryMapper.deleteByPostId(postId);
        sysPostTagMapper.deleteByPostId(postId);
        sysPostMapper.deletePost(id);
    }

    @Override
    @CacheEvict(value = {"post:page", "posts", "site:stats"}, allEntries = true)
    @Transactional(rollbackFor = Exception.class)
    public void updatePost(Integer id, SysPost sysPost) {
        sysPostMapper.updatePost(id, sysPost);
        Long postId = id.longValue();
        // 重新绑定分类
        sysPostCategoryMapper.unbindAllCategories(postId);
        bindCategories(postId, sysPost.getCategoryIds());
        // 重新绑定标签
        sysPostTagMapper.unbindAllTags(postId);
        bindTags(postId, sysPost.getTagIds());
    }

    @Override
    @Cacheable(cacheNames = "post:page", key = "#pageNum + '_' + #pageSize + '_' " +
            "+ (#keyword != null ? #keyword : '') + '_' " +
            "+ (#isPublished != null ? #isPublished : '') + '_' " +
            "+ (#isFeatured != null ? #isFeatured : '') + '_' " +
            "+ (#orderBy != null ? #orderBy : '')")
    public PageInfo<SysPostVo> findByPage(Integer pageNum, Integer pageSize, String keyword, Integer isPublished, Integer isFeatured, String orderBy) {
        // 验证排序字段，防止 SQL 注入
        String safeOrderBy = null;
        if (StringUtils.hasText(orderBy)) {
            String[] parts = orderBy.split(",");
            StringBuilder sb = new StringBuilder();
            for (String part : parts) {
                String trimmed = part.trim();
                // 提取字段名和方向
                String[] tokens = trimmed.split("\\s+");
                String field = tokens[0].toLowerCase();
                String direction = tokens.length > 1 ? tokens[1].toLowerCase() : "asc";

                if (!ALLOWED_ORDER_FIELDS.contains(field)) {
                    throw new BusinessException(ResultCodeEnum.PARAM_ERROR);
                }
                if (!direction.equals("asc") && !direction.equals("desc")) {
                    throw new BusinessException(ResultCodeEnum.PARAM_ERROR);
                }

                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(field).append(" ").append(direction.toUpperCase());
            }
            safeOrderBy = sb.toString();
        }

        PageHelper.startPage(pageNum, pageSize);
        List<SysPostVo> byPage = sysPostMapper.findByPage(keyword, isFeatured, isPublished, safeOrderBy);
        log.info("查询到的数据为：{}", byPage);
        return new PageInfo<>(byPage);
    }

    @Override
    @CacheEvict(value = {"post:page", "posts", "site:stats"}, allEntries = true)
    public void updateByIdForFeatured(Integer id, Integer isFeatured) {
        sysPostMapper.updateByIdForFeatured(id, isFeatured);
    }

    @Override
    @CacheEvict(value = {"post:page", "posts", "site:stats"}, allEntries = true)
    public void updateByIdForPublish(Integer id, Integer isPublished) {
        sysPostMapper.updateByIdForPublish(id, isPublished);
    }

    // ========== 私有辅助方法 ==========

    private void bindCategories(Long postId, List<Long> categoryIds) {
        if (postId == null || CollectionUtils.isEmpty(categoryIds)) return;
        for (Long categoryId : categoryIds) {
            if (categoryId != null) {
                sysPostCategoryMapper.bindCategory(postId, categoryId);
            }
        }
    }

    private void bindTags(Long postId, List<Long> tagIds) {
        if (postId == null || CollectionUtils.isEmpty(tagIds)) return;
        for (Long tagId : tagIds) {
            if (tagId != null) {
                sysPostTagMapper.bindTag(postId, tagId);
            }
        }
    }
}
