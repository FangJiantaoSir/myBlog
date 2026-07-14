package cn.itFang.service.impl.Token;

import cn.itFang.mapper.UserMapper;
import cn.itFang.pojo.LoginUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pojo.system.SysUser;

import java.util.Objects;

@Service
public class UserDetailsImpl implements UserDetailsService {

    @Autowired
    private UserMapper userMapper;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //根据用户名查询用户信息
        SysUser sysUser = userMapper.selectUserInfoByUsername(username);
        //根据用户名查询权限信息
        if(Objects.isNull(sysUser))
            throw new UsernameNotFoundException("用户名不存在");

        return new LoginUser(sysUser);
    }
}
