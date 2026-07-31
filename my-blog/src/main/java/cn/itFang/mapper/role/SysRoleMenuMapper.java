package cn.itFang.mapper.role;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Mapper
public interface SysRoleMenuMapper {
    Set<String> findPermsByRoleId(@Param("roleIds") List<Long> roleIds);

    /**
     * 批量查询角色的菜单名
     * @param roleIds 角色ID列表
     * @return List<Map> 每个Map包含 role_id(Long) 和 menuName(String)
     */
    List<Map<String, Object>> findMenuNamesByRoleIds(@Param("roleIds") List<Long> roleIds);

    /**
     * 查询角色已分配的菜单ID列表
     */
    List<Long> findMenuIdsByRoleId(@Param("roleId") Long roleId);

    /**
     * 删除角色的所有菜单关联
     */
    int deleteByRoleId(@Param("roleId") Long roleId);

    /**
     * 批量插入角色菜单关联
     */
    int batchInsert(@Param("roleId") Long roleId, @Param("menuIds") List<Long> menuIds);
}
