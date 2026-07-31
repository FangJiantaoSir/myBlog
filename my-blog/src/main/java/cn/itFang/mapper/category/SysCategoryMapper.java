package cn.itFang.mapper.category;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import pojo.system.SysCategory;

import java.util.List;

@Mapper
public interface SysCategoryMapper {

    List<SysCategory> findAll();

    List<SysCategory> findByPage(@Param("keyword") String keyword,
                                 @Param("isPublished") Integer isPublished);

    SysCategory findById(@Param("id") Long id);

    /**
     * 已发布分类总数（站点统计用）
     */
    long countPublished();

    void insert(SysCategory sysCategory);

    int updateById(SysCategory sysCategory);

    void deleteById(@Param("id") Long id);
}
