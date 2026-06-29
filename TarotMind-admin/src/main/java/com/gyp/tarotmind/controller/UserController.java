package com.gyp.tarotmind.controller;

import com.gyp.tarotmind.common.Result;
import com.gyp.tarotmind.pojo.LoginResponse;
import com.gyp.tarotmind.service.UserService;
import com.gyp.tarotmind.service.VerifyCodeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@Tag(name = "用户管理", description = "用户注册、登录等相关接口")
public class UserController {

    private final UserService userService;
    private final VerifyCodeService verifyCodeService;

    public UserController(UserService userService, VerifyCodeService verifyCodeService) {
        this.userService = userService;
        this.verifyCodeService = verifyCodeService;
    }

    @PostMapping("/send-code")
    @Operation(summary = "发送注册验证码", description = "向指定邮箱发送6位数字验证码（用于注册）")
    public Result<String> sendCode(@Valid @RequestBody SendCodeRequest request) {
        String message = verifyCodeService.generateAndSendCode(request.getEmail());
        return Result.success(message);
    }

    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "使用邮箱+验证码进行用户注册")
    public Result<String> register(@Valid @RequestBody RegisterRequest request) {
        userService.registerByEmail(
                request.getEmail(),
                request.getPassword(),
                request.getNickname(),
                request.getCode()
        );
        return Result.success("注册成功");
    }

    @PostMapping("/send-login-code")
    @Operation(summary = "发送登录验证码", description = "向指定邮箱发送6位数字验证码（用于登录）")
    public Result<String> sendLoginCode(@Valid @RequestBody SendLoginCodeRequest request) {
        String message = verifyCodeService.generateAndSendCode(request.getEmail());
        return Result.success(message);
    }

    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "使用邮箱+密码+验证码进行登录，成功后返回JWT令牌和用户信息")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse loginResponse = userService.login(
                request.getEmail(),
                request.getPassword(),
                request.getCode()
        );
        return Result.success("登录成功", loginResponse);
    }

    @Data
    public static class SendCodeRequest {

        @NotBlank(message = "邮箱不能为空")
        @Email(message = "邮箱格式不正确")
        private String email;
    }

    @Data
    public static class SendLoginCodeRequest {

        @NotBlank(message = "邮箱不能为空")
        @Email(message = "邮箱格式不正确")
        private String email;
    }

    @Data
    public static class RegisterRequest {

        @NotBlank(message = "邮箱不能为空")
        @Email(message = "邮箱格式不正确")
        private String email;

        @NotBlank(message = "密码不能为空")
        @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d)[a-zA-Z\\d]{1,6}$", message = "密码必须是英文和数字的组合，且不能超过6位")
        private String password;

        @NotBlank(message = "验证码不能为空")
        @Pattern(regexp = "^\\d{6}$", message = "验证码必须为6位数字")
        private String code;

        @Size(max = 6, message = "昵称不能超过6个字")
        private String nickname;
    }

    @Data
    public static class LoginRequest {

        @NotBlank(message = "邮箱不能为空")
        @Email(message = "邮箱格式不正确")
        private String email;

        @NotBlank(message = "密码不能为空")
        private String password;

        @NotBlank(message = "验证码不能为空")
        @Pattern(regexp = "^\\d{6}$", message = "验证码必须为6位数字")
        private String code;
    }
}
