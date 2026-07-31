package cn.itFang.service.index;

import dto.system.SysSiteSettingDto;

import java.util.Map;

public interface SiteService {

    Map<String, Object> getSiteInfo();

    Map<String, Object> getSiteStats();

    void updateSiteSetting(SysSiteSettingDto dto);
}
