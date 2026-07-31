package cn.itFang.service.impl.home;

import cn.itFang.mapper.category.SysCategoryMapper;
import cn.itFang.mapper.comment.SysCommentMapper;
import cn.itFang.mapper.post.PostMapper;
import cn.itFang.mapper.site.SysSiteSettingMapper;
import cn.itFang.mapper.tag.SysTagMapper;
import cn.itFang.service.index.SiteService;
import dto.system.SysSiteSettingDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import pojo.system.SysSiteSetting;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class SiteServiceImpl implements SiteService {

    private final SysSiteSettingMapper sysSiteSettingMapper;
    private final PostMapper postMapper;
    private final SysCategoryMapper sysCategoryMapper;
    private final SysTagMapper sysTagMapper;
    private final SysCommentMapper sysCommentMapper;

    @Override
    @Cacheable(cacheNames = "site:info", key = "'info'")
    public Map<String, Object> getSiteInfo() {
        SysSiteSetting setting = sysSiteSettingMapper.selectOne();
        Map<String, Object> siteInfo = new HashMap<>();
        if (setting != null) {
            siteInfo.put("title", setting.getTitle());
            siteInfo.put("subtitle", setting.getSubtitle());
            siteInfo.put("description", setting.getDescription());
            siteInfo.put("author", setting.getAuthor());
            siteInfo.put("avatar", setting.getAvatar());
            siteInfo.put("email", setting.getEmail());
            siteInfo.put("github", setting.getGithub());
            siteInfo.put("icp", setting.getIcp());
            siteInfo.put("since", setting.getSince());
        } else {
            siteInfo.put("title", "My Blog");
            siteInfo.put("subtitle", "探索技术之美");
            siteInfo.put("description", "欢迎来到我的个人空间");
            siteInfo.put("author", "itFang");
            siteInfo.put("avatar", "");
            siteInfo.put("email", "");
            siteInfo.put("github", "");
            siteInfo.put("icp", "");
            siteInfo.put("since", 2024);
        }
        return siteInfo;
    }

    @Override
    @Cacheable(cacheNames = "site:stats", key = "'stats'")
    public Map<String, Object> getSiteStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("postCount", postMapper.countPublished());
        stats.put("draftCount", postMapper.countDrafts());
        stats.put("categoryCount", sysCategoryMapper.countPublished());
        stats.put("tagCount", sysTagMapper.countPublished());
        stats.put("commentCount", sysCommentMapper.countApproved());
        stats.put("pendingCommentCount", sysCommentMapper.countPending());
        stats.put("totalViews", postMapper.sumViews());
        return stats;
    }

    @Override
    @CacheEvict(cacheNames = {"site:info", "site:stats"}, allEntries = true)
    public void updateSiteSetting(SysSiteSettingDto dto) {
        SysSiteSetting setting = new SysSiteSetting();
        BeanUtils.copyProperties(dto, setting);
        SysSiteSetting existing = sysSiteSettingMapper.selectOne();
        if (existing != null) {
            setting.setId(existing.getId());
            sysSiteSettingMapper.update(setting);
        } else {
            sysSiteSettingMapper.insert(setting);
        }
        log.info("站点配置已更新, 清除缓存 site:info / site:stats");
    }
}
