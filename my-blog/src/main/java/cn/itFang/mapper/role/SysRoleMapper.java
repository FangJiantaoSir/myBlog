package cn.itFang.mapper.role;

import org.apache.ibatis.annotations.Mapper;
import pojo.system.SysRole;

import java.util.List;
import java.util.Set;

@Mapper
public interface SysRoleMapper {

    Set<String> selectRoleInfoByUserId(Long id);

    List<SysRole> findByPage(String keyword);

    List<SysRole> findAll();

    int insert(SysRole sysRole);

    void deleteById(Long id);

    int updateById(SysRole sysRole);
}
