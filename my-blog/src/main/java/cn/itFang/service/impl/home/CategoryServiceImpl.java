package cn.itFang.service.impl.home;

import cn.itFang.mapper.category.SysCategoryMapper;
import cn.itFang.service.index.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import pojo.system.SysCategory;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    private final SysCategoryMapper sysCategoryMapper;

    @Override
    @Cacheable(cacheNames = "category:list", key = "'all'")
    public List<SysCategory> getCategoryList() {
        return sysCategoryMapper.findAll();
    }
}
