package cn.itFang.service.impl.system;

import cn.itFang.mapper.tag.SysTagMapper;
import cn.itFang.service.system.SysTagService;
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
import pojo.system.SysTag;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SysTagServiceImpl implements SysTagService {

    private final SysTagMapper sysTagMapper;

    @Override
    @Cacheable(cacheNames = "tag:page", key = "#pageNum + '_' + #pageSize + '_' " +
            "+ (#keyword != null ? #keyword : '') + '_' " +
            "+ (#isPublished != null ? #isPublished : '')")
    public PageInfo<SysTag> findByPage(Integer pageNum, Integer pageSize, String keyword, Integer isPublished) {
        PageHelper.startPage(pageNum, pageSize);
        List<SysTag> list = sysTagMapper.findByPage(keyword, isPublished);
        log.info("标签分页查询结果: {}", list);
        return new PageInfo<>(list);
    }

    @Override
    public SysTag findById(Long id) {
        return sysTagMapper.findById(id);
    }

    @Override
    @CacheEvict(cacheNames = {"tag:page", "tag:list", "site:stats"}, allEntries = true)
    public void createTag(SysTag sysTag) {
        if (!StringUtils.hasText(sysTag.getName())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        sysTagMapper.insert(sysTag);
        log.info("新增标签成功: {}", sysTag);
    }

    @Override
    @CacheEvict(cacheNames = {"tag:page", "tag:list", "site:stats"}, allEntries = true)
    public void updateTag(SysTag sysTag) {
        if (sysTag.getId() == null) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        int rows = sysTagMapper.updateById(sysTag);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        log.info("修改标签成功: {}", sysTag);
    }

    @Override
    @CacheEvict(cacheNames = {"tag:page", "tag:list", "site:stats"}, allEntries = true)
    public void deleteTag(Long id) {
        sysTagMapper.deleteById(id);
        log.info("删除标签成功, id={}", id);
    }
}
