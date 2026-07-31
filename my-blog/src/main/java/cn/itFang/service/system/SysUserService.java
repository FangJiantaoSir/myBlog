package cn.itFang.service.system;

import com.github.pagehelper.PageInfo;
import dto.system.SysUserCreateDto;
import vo.system.SysUserVo;

public interface SysUserService {
    PageInfo<SysUserVo> findByPage(Integer pageNum, Integer pageSize, String keyword);

    void createUser(SysUserCreateDto dto);

    void updateUser(SysUserVo vo);

    void updateUserStatus(Long id, Integer status);

    void deleteUser(Long id);
}
