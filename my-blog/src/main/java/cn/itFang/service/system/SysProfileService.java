package cn.itFang.service.system;

import dto.system.SysUserDto;
import org.springframework.web.multipart.MultipartFile;
import vo.system.SysUserVo;

public interface SysProfileService {

    SysUserVo getProfile(Long id);

    void updateProfile(SysUserDto sysUserDto, Long userId);

    void updatePassword(Long userId, String oldPassword, String newPassword);

    String uploadAvatar(Long userId, MultipartFile file);
}
