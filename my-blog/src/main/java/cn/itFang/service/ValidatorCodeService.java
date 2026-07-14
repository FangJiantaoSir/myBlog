package cn.itFang.service;

import vo.ValidateCodeVo;

public interface ValidatorCodeService {

    ValidateCodeVo getValidateCode();

    void deleteValidateCode(String key);
}
