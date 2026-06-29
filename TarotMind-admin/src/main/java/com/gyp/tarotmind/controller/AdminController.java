package com.gyp.tarotmind.controller;

import com.gyp.tarotmind.annotation.RequireRole;
import com.gyp.tarotmind.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@Tag(name = "管理员接口", description = "仅管理员可访问的接口")
public class AdminController {

    @GetMapping("/cards")
    @Operation(summary = "获取塔罗牌列表", description = "仅管理员可访问")
    @RequireRole("ADMIN")
    public Result<String> getCardList() {
        return Result.success("塔罗牌列表（敬请期待）");
    }

    @PostMapping("/cards")
    @Operation(summary = "添加塔罗牌", description = "仅管理员可访问")
    @RequireRole("ADMIN")
    public Result<String> addCard(@RequestBody String cardData) {
        return Result.success("添加塔罗牌成功（敬请期待）");
    }

    @GetMapping("/spreads")
    @Operation(summary = "获取牌阵列表", description = "仅管理员可访问")
    @RequireRole("ADMIN")
    public Result<String> getSpreadList() {
        return Result.success("牌阵列表（敬请期待）");
    }

    @GetMapping("/users")
    @Operation(summary = "获取用户列表", description = "仅管理员可访问")
    @RequireRole("ADMIN")
    public Result<String> getUserList() {
        return Result.success("用户列表（敬请期待）");
    }
}
