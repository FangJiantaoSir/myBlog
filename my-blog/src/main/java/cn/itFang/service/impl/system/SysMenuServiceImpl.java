package cn.itFang.service.impl.system;

import cn.itFang.mapper.menu.SysMenuMapper;
import cn.itFang.service.system.SysMenuService;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pojo.system.SysMenu;
import vo.system.SysMenuVo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class SysMenuServiceImpl implements SysMenuService {

    @Autowired
    private SysMenuMapper sysmenuMapper;

    @Override
    @Cacheable(cacheNames = "menuTree", key = "'all'")
    public List<SysMenuVo> getMenuTree() {
        // 1. 一次性查询所有有效菜单（仅1次SQL）
        List<SysMenuVo> allMenuList = sysmenuMapper.selectAllMenu();
        // 2. 用map存储 id -> 菜单对象，方便快速匹配
        Map<Long, SysMenuVo> menuMap = new HashMap<>();
        for (SysMenuVo vo : allMenuList) {
            menuMap.put(vo.getId(), vo);
        }

        // 3. 存放最终根节点集合（parentId=0）
        List<SysMenuVo> rootTree = new ArrayList<>();

        // 4. 遍历所有菜单，给父节点填充children
        for (SysMenuVo vo : allMenuList) {
            Long parentId = vo.getParentId();
            // 父ID=0，属于根节点，直接加入结果
            if (parentId == null || parentId == 0) {
                rootTree.add(vo);
            } else {
                // 找到父菜单，把当前菜单加入父的children
                SysMenuVo parentMenu = menuMap.get(parentId);
                if (parentMenu != null) {
                    parentMenu.getChildren().add(vo);
                } else {
                    rootTree.add(vo);
                }
            }
        }
        log.info("菜单树：{}", rootTree);
        return rootTree;
    }

    @Override
    public SysMenuVo getMenuInfoById(Long id) {
        if (id == null) return null;
        return sysmenuMapper.selectById(id);
    }

    @Override
    @CacheEvict(cacheNames = "menuTree", allEntries = true)
    public void createMenu(SysMenu sysMenu) {
        if (!StringUtils.hasText(sysMenu.getMenuName())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (sysMenu.getParentId() == null) {
            sysMenu.setParentId(0L);
        }
        if (sysMenu.getMenuType() == null) {
            sysMenu.setMenuType(1);
        }
        int rows = sysmenuMapper.insert(sysMenu);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        log.info("创建菜单成功：{}", sysMenu);
    }

    @Override
    @CacheEvict(cacheNames = "menuTree", allEntries = true)
    public void updateMenu(SysMenu sysMenu) {
        if (sysMenu.getId() == null || !StringUtils.hasText(sysMenu.getMenuName())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (sysMenu.getParentId() != null && sysMenu.getParentId().equals(sysMenu.getId())) {
            throw new BusinessException(ResultCodeEnum.PARAM_ERROR);
        }
        int rows = sysmenuMapper.updateById(sysMenu);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        log.info("修改菜单成功：{}", sysMenu);
    }

    @Override
    @CacheEvict(cacheNames = "menuTree", allEntries = true)
    public void deleteMenu(Long id) {
        if (id == null) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        int rows = sysmenuMapper.deleteById(id);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        log.info("删除菜单成功，id={}", id);
    }
}
