package cn.itFang.service.impl.Token;

import cn.itFang.mapper.role.SysRoleMenuMapper;
import cn.itFang.mapper.user.SysUserMapper;
import cn.itFang.mapper.user.SysUserRoleMapper;
import cn.itFang.pojo.LoginUser;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pojo.system.SysUser;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserDetailsImpl implements UserDetailsService {

    private final SysUserMapper sysUserMapper;
    private final SysUserRoleMapper sysUserRoleMapper;
    private final SysRoleMenuMapper sysRoleMenuMapper;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //根据用户名查询用户信息
        SysUser sysUser = sysUserMapper.selectUserInfoByUsername(username);
        if(Objects.isNull(sysUser))
            throw new UsernameNotFoundException("用户名不存在");
        //根据用户名查询权限信息

        List<Long> roleId = sysUserRoleMapper.findRoleIdByUserId(sysUser.getId()) ;

        log.info("用户名{}查询到的角色id为{} , 权限信息为:{}",username,roleId ,sysRoleMenuMapper.findPermsByRoleId(roleId));
        return new LoginUser(sysUser , sysRoleMenuMapper.findPermsByRoleId(roleId));
    }
}
