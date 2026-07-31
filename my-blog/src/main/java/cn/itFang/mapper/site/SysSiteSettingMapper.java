package cn.itFang.mapper.site;

import org.apache.ibatis.annotations.Mapper;
import pojo.system.SysSiteSetting;

@Mapper
public interface SysSiteSettingMapper {

    SysSiteSetting selectOne();

    int insert(SysSiteSetting record);

    int update(SysSiteSetting record);

}
