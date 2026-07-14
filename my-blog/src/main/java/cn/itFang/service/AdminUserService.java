package cn.itFang.service;

import dto.LoginDto;
import vo.LoginVo;

public interface AdminUserService {
    void checkCaptcha(LoginDto loginDto) ;

}
