package cn.itFang.service.impl.home;

import cn.itFang.mapper.post.PostMapper;
import cn.itFang.mapper.post.SysPostCategoryMapper;
import cn.itFang.mapper.post.SysPostTagMapper;
import cn.itFang.service.index.PostService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import pojo.system.SysPost;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostServiceImpl implements PostService {
    private final PostMapper postMapper;
    private final SysPostCategoryMapper sysPostCategoryMapper;
    private final SysPostTagMapper sysPostTagMapper;

    @Override
    @Cacheable(cacheNames = "posts", key = "#id")
    public SysPost getPostDetail(Long id) {
        SysPost i = postMapper.getPostDetail(id);
        if(i == null || !StringUtils.hasText(i.getTitle())){
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        // 填充分类与标签对象，供前台展示
        i.setCategories(sysPostCategoryMapper.findCategoriesByPostId(id));
        i.setTags(sysPostTagMapper.findTagsByPostId(id));
        return i ;
    }

    @Override
    @Cacheable(cacheNames = "posts",
            key = "#pageNum + '_' + #pageSize + '_' " +
                    "+ (#keyword != null ? #keyword : '') + '_' " +
                    "+ (#categoryId != null ? #categoryId : '') + '_' " +
                    "+ (#tagId != null ? #tagId : '')")
    public PageInfo<SysPost> findByPage(Integer pageNum, Integer pageSize, String keyword, Long categoryId, Long tagId) {
        PageHelper.startPage(pageNum, pageSize);
        // 当无任何过滤条件时，走原 findByPage（与历史行为一致）
        List<SysPost> list;
        if (!StringUtils.hasText(keyword) && categoryId == null && tagId == null) {
            list = postMapper.findByPage();
        } else {
            list = postMapper.findByCondition(keyword, categoryId, tagId);
        }
        return new PageInfo<>(list);
    }

    @Override
    @Cacheable(cacheNames = "posts", key = "'featured'")
    public List<SysPost> findFeatured() {
        return postMapper.findFeatured();
    }
}
