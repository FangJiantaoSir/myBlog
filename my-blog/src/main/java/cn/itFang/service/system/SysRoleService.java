package cn.itFang.service.system;

import com.github.pagehelper.PageInfo;
import pojo.system.SysRole;
import vo.system.SysRoleVo;

import java.util.List;

public interface SysRoleService {
    PageInfo<SysRoleVo> findByPage(Integer pageNum, Integer pageSize, String keyword);

    List<SysRole> findAll();

    void createRole(SysRole sysRole);

    void deleteRole(Long id);

    void updateRole(SysRole sysRole);

    List<Long> getRoleMenuIds(Long roleId);

    void assignRoleMenus(Long roleId, List<Long> menuIds);
}
