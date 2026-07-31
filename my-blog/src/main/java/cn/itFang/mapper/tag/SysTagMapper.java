package cn.itFang.mapper.tag;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import pojo.system.SysTag;

import java.util.List;

@Mapper
public interface SysTagMapper {

    List<SysTag> findAll();

    List<SysTag> findByPage(@Param("keyword") String keyword,
                             @Param("isPublished") Integer isPublished);

    SysTag findById(@Param("id") Long id);

    /**
     * 已发布标签总数（站点统计用）
     */
    long countPublished();

    void insert(SysTag sysTag);

    int updateById(SysTag sysTag);

    void deleteById(@Param("id") Long id);
}
