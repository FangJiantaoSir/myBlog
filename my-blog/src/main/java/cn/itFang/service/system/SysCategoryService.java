package cn.itFang.service.system;

import com.github.pagehelper.PageInfo;
import pojo.system.SysCategory;

public interface SysCategoryService {

    PageInfo<SysCategory> findByPage(Integer pageNum, Integer pageSize, String keyword, Integer isPublished);

    SysCategory findById(Long id);

    void createCategory(SysCategory sysCategory);

    void updateCategory(SysCategory sysCategory);

    void deleteCategory(Long id);
}
