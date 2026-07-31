package cn.itFang.service.system;

import com.github.pagehelper.PageInfo;
import pojo.system.SysTag;

public interface SysTagService {

    PageInfo<SysTag> findByPage(Integer pageNum, Integer pageSize, String keyword, Integer isPublished);

    SysTag findById(Long id);

    void createTag(SysTag sysTag);

    void updateTag(SysTag sysTag);

    void deleteTag(Long id);
}
