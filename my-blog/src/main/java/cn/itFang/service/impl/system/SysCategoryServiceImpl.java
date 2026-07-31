package cn.itFang.service.impl.system;

import cn.itFang.mapper.category.SysCategoryMapper;
import cn.itFang.service.system.SysCategoryService;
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
import pojo.system.SysCategory;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SysCategoryServiceImpl implements SysCategoryService {

    private final SysCategoryMapper sysCategoryMapper;

    @Override
    @Cacheable(cacheNames = "category:page", key = "#pageNum + '_' + #pageSize + '_' " +
            "+ (#keyword != null ? #keyword : '') + '_' " +
            "+ (#isPublished != null ? #isPublished : '')")
    public PageInfo<SysCategory> findByPage(Integer pageNum, Integer pageSize, String keyword, Integer isPublished) {
        PageHelper.startPage(pageNum, pageSize);
        List<SysCategory> list = sysCategoryMapper.findByPage(keyword, isPublished);
        log.info("分类分页查询结果: {}", list);
        return new PageInfo<>(list);
    }

    @Override
    public SysCategory findById(Long id) {
        return sysCategoryMapper.findById(id);
    }

    @Override
    @CacheEvict(cacheNames = {"category:page", "category:list", "site:stats"}, allEntries = true)
    public void createCategory(SysCategory sysCategory) {
        if (!StringUtils.hasText(sysCategory.getName())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        sysCategoryMapper.insert(sysCategory);
        log.info("新增分类成功: {}", sysCategory);
    }

    @Override
    @CacheEvict(cacheNames = {"category:page", "category:list", "site:stats"}, allEntries = true)
    public void updateCategory(SysCategory sysCategory) {
        if (sysCategory.getId() == null) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        int rows = sysCategoryMapper.updateById(sysCategory);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        log.info("修改分类成功: {}", sysCategory);
    }

    @Override
    @CacheEvict(cacheNames = {"category:page", "category:list", "site:stats"}, allEntries = true)
    public void deleteCategory(Long id) {
        sysCategoryMapper.deleteById(id);
        log.info("删除分类成功, id={}", id);
    }
}
