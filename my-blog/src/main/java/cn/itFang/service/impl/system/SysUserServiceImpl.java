package cn.itFang.service.impl.system;

import cn.itFang.mapper.user.SysUserMapper;
import cn.itFang.mapper.user.SysUserRoleMapper;
import cn.itFang.service.system.SysUserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import dto.system.SysUserCreateDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import vo.system.SysUserVo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SysUserServiceImpl implements SysUserService {
    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
//    @Cacheable(value = "user", key = "#root.methodName")
    public PageInfo<SysUserVo> findByPage(Integer pageNum, Integer pageSize, String keyword) {
        PageHelper.startPage(pageNum, pageSize);
        List<SysUserVo> list = sysUserRoleMapper.findByKeyword(keyword);

        if (!list.isEmpty()) {
            List<Long> userIds = list.stream()
                    .map(SysUserVo::getId)
                    .collect(Collectors.toList());

            // 批量查询角色名
            List<Map<String, Object>> roleNameList = sysUserRoleMapper.findRoleNamesByUserIds(userIds);
            Map<Long, List<String>> roleNameMap = roleNameList.stream()
                    .collect(Collectors.groupingBy(
                            row -> ((Number) row.get("user_id")).longValue(),
                            Collectors.mapping(
                                    row -> (String) row.get("roleName"),
                                    Collectors.toList()
                            )
                    ));

            // 批量查询角色ID
            List<Map<String, Object>> roleIdList = sysUserRoleMapper.findRoleIdsByUserIds(userIds);
            Map<Long, List<Long>> roleIdMap = roleIdList.stream()
                    .collect(Collectors.groupingBy(
                            row -> ((Number) row.get("user_id")).longValue(),
                            Collectors.mapping(
                                    row -> ((Number) row.get("roleId")).longValue(),
                                    Collectors.toList()
                            )
                    ));

            for (SysUserVo vo : list) {
                vo.setRoleNames(roleNameMap.getOrDefault(vo.getId(), new ArrayList<>()));
                vo.setRoleIds(roleIdMap.getOrDefault(vo.getId(), new ArrayList<>()));
            }
        }

        return new PageInfo<>(list);
    }

    @Override
    public void createUser(SysUserCreateDto dto) {
        // 参数校验
        if (!StringUtils.hasText(dto.getUserName()) || !StringUtils.hasText(dto.getPassword())) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (dto.getRoleIds() == null || dto.getRoleIds().isEmpty()) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }

        // 加密密码
        String encodedPassword = passwordEncoder.encode(dto.getPassword());
        dto.setPassword(encodedPassword);

        // 保存用户，返回自增 ID
        int rows = sysUserMapper.insert(dto);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }

        // 批量保存用户角色关联
        sysUserRoleMapper.insertUserRoles(dto.getId(), dto.getRoleIds());

        log.info("创建用户成功，userId={}，roleIds={}", dto.getId(), dto.getRoleIds());
    }

    @Override
    public void updateUser(SysUserVo vo) {
        if (vo.getId() == null) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        int rows = sysUserMapper.updateUser(vo);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }

        // 更新角色关联：先删除旧关联，再插入新关联（roleIds 为空则清空）
        if (vo.getRoleIds() != null) {
            sysUserRoleMapper.deleteByUserId(vo.getId());
            if (!vo.getRoleIds().isEmpty()) {
                sysUserRoleMapper.insertUserRoles(vo.getId(), vo.getRoleIds());
            }
        }

        log.info("更新用户成功，userId={}，roleIds={}", vo.getId(), vo.getRoleIds());
    }

    @Override
    public void updateUserStatus(Long id, Integer status) {
        sysUserMapper.updateUserStatus(id, status);
    }

    @Override
    public void deleteUser(Long id) {
        sysUserMapper.deleteUser(id);
    }
}
