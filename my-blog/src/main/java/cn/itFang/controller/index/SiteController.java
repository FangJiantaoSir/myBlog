package cn.itFang.controller.index;

import cn.itFang.service.index.SiteService;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/site")
@Tag(name = "SiteController", description = "站点信息")
@RequiredArgsConstructor
public class SiteController {

    private final SiteService siteService;

    @GetMapping("/info")
    @Operation(summary = "获取站点信息")
    public Result getSiteInfo() {
        return Result.build(siteService.getSiteInfo(), ResultCodeEnum.SUCCESS);
    }

    @GetMapping("/stats")
    @Operation(summary = "获取统计数据")
    public Result getSiteStats() {
        return Result.build(siteService.getSiteStats(), ResultCodeEnum.SUCCESS);
    }
}