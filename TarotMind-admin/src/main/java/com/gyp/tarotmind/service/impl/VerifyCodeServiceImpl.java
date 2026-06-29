package com.gyp.tarotmind.service.impl;

import com.gyp.tarotmind.service.EmailService;
import com.gyp.tarotmind.service.VerifyCodeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class VerifyCodeServiceImpl implements VerifyCodeService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private EmailService emailService;

    private static final String CODE_PREFIX = "verify:code:";
    private static final String COUNT_PREFIX = "verify:count:";
    private static final long EXPIRE_TIME = 180;
    private static final int MAX_SEND_COUNT = 10;
    private static final long SEND_INTERVAL = 60;

    @Override
    public String generateAndSendCode(String email) {
        String countKey = COUNT_PREFIX + email;
        String countStr = redisTemplate.opsForValue().get(countKey);
        int currentCount = countStr == null ? 0 : Integer.parseInt(countStr);

        if (currentCount >= MAX_SEND_COUNT) {
            throw new RuntimeException("验证码发送次数已达上限，请5分钟后再试");
        }

        String code = generateCode(6);

        redisTemplate.opsForValue().set(CODE_PREFIX + email, code, EXPIRE_TIME, TimeUnit.SECONDS);

        redisTemplate.opsForValue().set(countKey, String.valueOf(currentCount + 1), 5, TimeUnit.MINUTES);

        emailService.sendVerificationCode(email, code);

        log.info("验证码生成成功，邮箱: {}, 剩余发送次数: {}", email, MAX_SEND_COUNT - currentCount - 1);

        return "验证码已发送";
    }

    @Override
    public boolean verifyCode(String email, String code) {
        String key = CODE_PREFIX + email;
        String storedCode = redisTemplate.opsForValue().get(key);

        if (storedCode == null) {
            throw new RuntimeException("验证码已过期或不存在");
        }

        if (!storedCode.equals(code)) {
            throw new RuntimeException("验证码错误");
        }

        redisTemplate.delete(key);

        return true;
    }

    private String generateCode(int length) {
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < length; i++) {
            code.append(random.nextInt(10));
        }
        return code.toString();
    }
}
