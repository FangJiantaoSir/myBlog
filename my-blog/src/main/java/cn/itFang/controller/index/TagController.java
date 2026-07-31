package cn.itFang.controller.index;

import cn.itFang.service.index.TagService;
import common.Result;
import common.ResultCodeEnum;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping
    @Operation(summary = "获取标签列表（前台，只返回已发布）")
    public Result getTagList() {
        return Result.build(tagService.getTagList(), ResultCodeEnum.SUCCESS);
    }
}
