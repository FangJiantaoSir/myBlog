package cn.itFang.service.impl.system;

import cn.itFang.mapper.role.SysRoleMapper;
import cn.itFang.mapper.role.SysRoleMenuMapper;
import cn.itFang.mapper.user.SysUserRoleMapper;
import cn.itFang.service.system.SysRoleService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pojo.system.SysRole;
import vo.system.SysRoleVo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SysRoleServiceImpl implements SysRoleService {
    @Autowired
    private SysRoleMapper sysRoleMapper;
    @Autowired
    private SysRoleMenuMapper sysRoleMenuMapper;
    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    @Override
    @Cacheable(cacheNames = "role:page", key = "#pageNum + '_' + #pageSize + '_' + (#keyword != null ? #keyword : '')")
    public PageInfo<SysRoleVo> findByPage(Integer pageNum, Integer pageSize, String keyword) {

        log.info("角色分页查询：pageNum={}, pageSize={}, keyword={}", pageNum, pageSize, keyword);
        PageHelper.startPage(pageNum, pageSize);
        List<SysRole> roleList = sysRoleMapper.findByPage(keyword);

        // 转换为 VO
        List<SysRoleVo> voList = roleList.stream().map(role -> {
            SysRoleVo vo = new SysRoleVo();
            BeanUtils.copyProperties(role, vo);
            return vo;
        }).collect(Collectors.toList());

        // 批量查询每个角色的菜单名
        if (!voList.isEmpty()) {
            List<Long> roleIds = voList.stream()
                    .map(SysRoleVo::getId)
                    .collect(Collectors.toList());
            List<Map<String, Object>> menuNameList = sysRoleMenuMapper.findMenuNamesByRoleIds(roleIds);

            Map<Long, List<String>> menuMap = menuNameList.stream()
                    .collect(Collectors.groupingBy(
                            row -> ((Number) row.get("role_id")).longValue(),
                            Collectors.mapping(
                                    row -> (String) row.get("menuName"),
                                    Collectors.toList()
                            )
                    ));

            for (SysRoleVo vo : voList) {
                vo.setMenuNames(menuMap.getOrDefault(vo.getId(), new ArrayList<>()));
            }
        }

        // 包装为正确的 PageInfo 避免分页信息及 PageSize 丢失
        PageInfo<SysRole> sysRolePageInfo = new PageInfo<>(roleList);
        PageInfo<SysRoleVo> pageInfoVo = new PageInfo<>();
        BeanUtils.copyProperties(sysRolePageInfo, pageInfoVo);
        pageInfoVo.setList(voList);
        return pageInfoVo;
    }

    @Override
    public List<SysRole> findAll() {
        return sysRoleMapper.findAll();
    }

    @Override
    @CacheEvict(cacheNames = "role:page", allEntries = true)
    public void createRole(SysRole sysRole) {
        //参数校验
        if (!StringUtils.hasText(sysRole.getRoleName()) || !StringUtils.hasText(sysRole.getRoleCode())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        int rows = sysRoleMapper.insert(sysRole);
        if(rows <=0){
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        log.info("新增角色成功，角色信息：{}", sysRole);
    }

    @Override
    @CacheEvict(cacheNames = "role:page", allEntries = true)
    public void deleteRole(Long id) {
        sysRoleMapper.deleteById(id) ;
    }

    @Override
    @Caching(evict = {
            @CacheEvict(cacheNames = "role:info", key = "#sysRole.id"),
            @CacheEvict(cacheNames = "role:page", allEntries = true)
    })
    public void updateRole(SysRole sysRole) {
        int i = sysRoleMapper.updateById(sysRole) ;
        if(i <=0){
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }
        log.info("修改角色成功，角色信息：{}", sysRole);
    }

    @Override
    public List<Long> getRoleMenuIds(Long roleId) {
        return sysRoleMenuMapper.findMenuIdsByRoleId(roleId);
    }

    @Override
    @CacheEvict(cacheNames = "role:page", allEntries = true)
    public void assignRoleMenus(Long roleId, List<Long> menuIds) {
        if (roleId == null) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        // 先删除旧的关联
        sysRoleMenuMapper.deleteByRoleId(roleId);
        // 再批量插入新的关联
        if (menuIds != null && !menuIds.isEmpty()) {
            sysRoleMenuMapper.batchInsert(roleId, menuIds);
        }
        log.info("分配角色菜单成功，roleId={}, menuIds={}", roleId, menuIds);
    }
}
