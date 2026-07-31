package cn.itFang.service.system;

import pojo.system.SysMenu;
import vo.system.SysMenuVo;

import java.util.List;

public interface SysMenuService {
    List<SysMenuVo> getMenuTree();

    SysMenuVo getMenuInfoById(Long id);

    void createMenu(SysMenu sysMenu);

    void updateMenu(SysMenu sysMenu);

    void deleteMenu(Long id);
}
