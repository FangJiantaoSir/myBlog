package cn.itFang.service.login;

import vo.ValidateCodeVo;

public interface ValidatorCodeService {

    ValidateCodeVo getValidateCode();

    void deleteValidateCode(String key);
}
