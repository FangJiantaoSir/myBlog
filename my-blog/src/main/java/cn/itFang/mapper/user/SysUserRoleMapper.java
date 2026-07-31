package cn.itFang.mapper.user;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import vo.system.SysUserVo;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysUserRoleMapper {
    List<Long> findRoleIdByUserId(Long id);

    List<SysUserVo> findByKeyword(String keyword);

    /**
     * 批量查询用户的角色名
     * @param userIds 用户ID列表
     * @return List<Map> 每个Map包含 user_id(Long) 和 roleName(String)
     */
    List<Map<String, Object>> findRoleNamesByUserIds(List<Long> userIds);

    /**
     * 批量查询用户的角色ID
     * @param userIds 用户ID列表
     * @return List<Map> 每个Map包含 user_id(Long) 和 roleId(Long)
     */
    List<Map<String, Object>> findRoleIdsByUserIds(List<Long> userIds);

    String findRoleNameByRoleId(Long roleId);

    int insertUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    /**
     * 批量插入用户角色关联
     */
    int insertUserRoles(@Param("userId") Long userId, @Param("roleIds") List<Long> roleIds);

    /**
     * 根据用户ID删除角色关联（逻辑删除）
     */
    int deleteByUserId(@Param("userId") Long userId);
}

