package cn.itFang.mapper.menu;

import org.apache.ibatis.annotations.Mapper;
import pojo.system.SysMenu;
import vo.system.SysMenuVo;

import java.util.List;

@Mapper
public interface SysMenuMapper {
    List<SysMenuVo> selectAllMenu();

    SysMenuVo selectById(Long id);

    int countByParentId(Long parentId);

    int insert(SysMenu sysMenu);

    int updateById(SysMenu sysMenu);

    int deleteById(Long id);
}
