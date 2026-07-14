package cn.itFang.mapper;

import org.apache.ibatis.annotations.Mapper;
import pojo.system.SysUser;

@Mapper
public interface UserMapper {

    String selectPasswordByUsername(String inputUsername);

    SysUser selectUserInfoByUsername(String inputUsername);
}
