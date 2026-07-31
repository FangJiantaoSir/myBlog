package cn.itFang.mapper.user;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import pojo.system.SysUser;
import vo.system.SysUserVo;

import java.util.List;

@Mapper
public interface SysUserMapper {

    void deleteUser(@Param("id") Long id);

    void updateUserStatus(@Param("id") Long id, @Param("status") Integer status) ;


    String selectPasswordByUsername(String inputUsername);

    SysUser selectUserInfoByUsername(String inputUsername);

    List<SysUser> findByKeyword(String keyword) ;

    SysUserVo getProfile(Long id) ;

    int updateProfile(SysUser sysUser);

    String selectPasswordById(Long id);

    int updatePassword(@Param("id") Long id, @Param("password") String password);

    int insert(SysUser sysUser);

    int updateUser(SysUserVo sysUserVo);
}