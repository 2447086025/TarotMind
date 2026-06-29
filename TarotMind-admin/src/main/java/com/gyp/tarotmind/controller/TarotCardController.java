package com.gyp.tarotmind.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gyp.tarotmind.annotation.RequireRole;
import com.gyp.tarotmind.common.Result;
import com.gyp.tarotmind.pojo.TarotCard;
import com.gyp.tarotmind.service.TarotCardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/card")
@Tag(name = "塔罗牌管理", description = "塔罗牌的增删改查接口")
@RequireRole("ADMIN")
public class TarotCardController {

    private final TarotCardService tarotCardService;

    public TarotCardController(TarotCardService tarotCardService) {
        this.tarotCardService = tarotCardService;
    }

    @GetMapping("/list")
    @Operation(summary = "分页查询塔罗牌列表", description = "支持按类型、牌组等条件筛选")
    public Result<Page<TarotCard>> list(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "牌类型（大阿尔卡纳/小阿尔卡纳）") @RequestParam(required = false) String type,
            @Parameter(description = "所属牌组（权杖/圣杯/宝剑/星币）") @RequestParam(required = false) String suit,
            @Parameter(description = "搜索关键词（中文名/英文名）") @RequestParam(required = false) String keyword) {

        Page<TarotCard> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<TarotCard> wrapper = new LambdaQueryWrapper<>();

        if (type != null && !type.isEmpty()) {
            wrapper.eq(TarotCard::getType, type);
        }
        if (suit != null && !suit.isEmpty()) {
            wrapper.eq(TarotCard::getSuit, suit);
        }
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w
                    .like(TarotCard::getNameCn, keyword)
                    .or()
                    .like(TarotCard::getNameEn, keyword)
            );
        }

        wrapper.orderByAsc(TarotCard::getNumberNo)
                .orderByDesc(TarotCard::getCreateTime);

        Page<TarotCard> result = tarotCardService.page(page, wrapper);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询塔罗牌详情", description = "获取单张塔罗牌的完整信息")
    public Result<TarotCard> getById(@PathVariable Long id) {
        TarotCard card = tarotCardService.getById(id);
        if (card == null) {
            return Result.error("塔罗牌不存在");
        }
        return Result.success(card);
    }

    @PostMapping
    @Operation(summary = "添加塔罗牌", description = "新增一张塔罗牌到数据库")
    public Result<String> add(@RequestBody TarotCard tarotCard) {
        boolean success = tarotCardService.save(tarotCard);
        if (success) {
            log.info("添加塔罗牌成功: id={}, nameCn={}", tarotCard.getId(), tarotCard.getNameCn());
            return Result.success("添加成功");
        } else {
            return Result.error("添加失败");
        }
    }

    @PutMapping
    @Operation(summary = "修改塔罗牌", description = "更新塔罗牌信息")
    public Result<String> update(@RequestBody TarotCard tarotCard) {
        if (tarotCard.getId() == null) {
            return Result.error("ID不能为空");
        }

        boolean success = tarotCardService.updateById(tarotCard);
        if (success) {
            log.info("修改塔罗牌成功: id={}", tarotCard.getId());
            return Result.success("修改成功");
        } else {
            return Result.error("修改失败");
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除塔罗牌", description = "根据ID删除塔罗牌")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = tarotCardService.removeById(id);
        if (success) {
            log.info("删除塔罗牌成功: id={}", id);
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    @GetMapping("/all")
    @Operation(summary = "获取所有塔罗牌（不分页）", description = "用于下拉选择等场景，仅返回基本信息")
    public Result<java.util.List<TarotCard>> getAll() {
        LambdaQueryWrapper<TarotCard> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(TarotCard::getId, TarotCard::getNameCn, TarotCard::getNameEn, TarotCard::getType, TarotCard::getSuit, TarotCard::getNumberNo)
                .orderByAsc(TarotCard::getNumberNo);
        java.util.List<TarotCard> list = tarotCardService.list(wrapper);
        return Result.success(list);
    }
}
