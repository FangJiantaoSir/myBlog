package cn.itFang.service.impl.home;

import cn.itFang.mapper.tag.SysTagMapper;
import cn.itFang.service.index.TagService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import pojo.system.SysTag;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TagServiceImpl implements TagService {

    private final SysTagMapper sysTagMapper;

    @Override
    @Cacheable(cacheNames = "tag:list", key = "'all'")
    public List<SysTag> getTagList() {
        return sysTagMapper.findAll();
    }
}
