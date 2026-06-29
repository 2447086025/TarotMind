package com.gyp.tarotmind.exception;

import com.gyp.tarotmind.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<String> handleValidationException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        String errorMessage = fieldErrors.stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));
        log.warn("参数校验失败: {}", errorMessage);
        return Result.error(400, errorMessage);
    }

    @ExceptionHandler(RuntimeException.class)
    public Result<String> handleRuntimeException(RuntimeException e) {
        String message = e.getMessage();

        if (message.contains("验证码")) {
            if (message.contains("过期") || message.contains("不存在")) {
                log.warn("验证码异常: {}", message);
                return Result.error(401, message);
            }
            if (message.contains("错误")) {
                log.warn("验证码异常: {}", message);
                return Result.error(402, message);
            }
            if (message.contains("发送次数") || message.contains("频率")) {
                log.warn("验证码发送限制: {}", message);
                return Result.error(429, message);
            }
        }

        if (message.contains("邮箱")) {
            if (message.contains("已注册")) {
                log.warn("注册失败: {}", message);
                return Result.error(409, message);
            }
            if (message.contains("尚未注册")) {
                log.warn("登录失败: {}", message);
                return Result.error(404, message);
            }
            if (message.contains("格式")) {
                log.warn("参数格式错误: {}", message);
                return Result.error(400, message);
            }
        }

        if (message.contains("密码")) {
            log.warn("密码错误: email可能为{}", message);
            return Result.error(403, message);
        }

        log.error("运行时异常: ", e);
        return Result.error(message);
    }

    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        log.error("系统异常: ", e);
        return Result.error("系统繁忙，请稍后再试");
    }
}
