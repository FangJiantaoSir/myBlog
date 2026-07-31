package cn.itFang.controller.system;

import cn.itFang.service.index.SiteService;
import common.Result;
import common.ResultCodeEnum;
import dto.system.SysSiteSettingDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/site")
@Tag(name = "SysSiteController", description = "后台站点设置")
@Slf4j
@RequiredArgsConstructor
public class SysSiteController {

    private final SiteService siteService;

    /**
     * 获取站点信息
     * GET /api/admin/site/info
     */
    @GetMapping("/info")
    @Operation(summary = "获取站点信息")
    public Result getSiteInfo() {
        return Result.build(siteService.getSiteInfo(), ResultCodeEnum.SUCCESS);
    }

    /**
     * 获取统计数据
     * GET /api/admin/site/stats
     */
    @GetMapping("/stats")
    @Operation(summary = "获取统计数据")
    public Result getSiteStats() {
        return Result.build(siteService.getSiteStats(), ResultCodeEnum.SUCCESS);
    }

    /**
    * 更新站点设置（后台）
    * PUT /api/admin/site/settings
    */
    @PutMapping("/settings")
    @Operation(summary = "更新站点设置")
    public Result updateSiteSettings(@RequestBody SysSiteSettingDto dto) {
        siteService.updateSiteSetting(dto);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }

}
