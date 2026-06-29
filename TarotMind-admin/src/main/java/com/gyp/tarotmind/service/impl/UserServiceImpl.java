package com.gyp.tarotmind.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gyp.tarotmind.mapper.UserMapper;
import com.gyp.tarotmind.pojo.LoginResponse;
import com.gyp.tarotmind.pojo.User;
import com.gyp.tarotmind.service.UserService;
import com.gyp.tarotmind.service.VerifyCodeService;
import com.gyp.tarotmind.utils.JwtUtils;
import cn.hutool.crypto.digest.DigestUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private VerifyCodeService verifyCodeService;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public void registerByEmail(String email, String password, String nickname, String code) {
        verifyCodeService.verifyCode(email, code);

        User existUser = lambdaQuery()
                .eq(User::getUsername, email)
                .one();
        if (existUser != null) {
            throw new RuntimeException("该邮箱已注册");
        }

        User user = new User();
        user.setUsername(email);
        user.setPassword(DigestUtil.md5Hex(password));
        user.setNickname(nickname);

        save(user);
    }

    @Override
    public LoginResponse login(String email, String password, String code) {
        log.info("用户登录请求: email={}", email);

        verifyCodeService.verifyCode(email, code);

        User user = lambdaQuery()
                .eq(User::getUsername, email)
                .one();

        if (user == null) {
            log.warn("登录失败：用户不存在 - {}", email);
            throw new RuntimeException("该邮箱尚未注册");
        }

        String encryptedPassword = DigestUtil.md5Hex(password);
        if (!encryptedPassword.equals(user.getPassword())) {
            log.warn("登录失败：密码错误 - {}", email);
            throw new RuntimeException("密码错误");
        }

        String role = user.getRole();
        if (role == null || role.isEmpty()) {
            role = "USER";
        }

        String token = JwtUtils.generateToken(user.getId(), user.getUsername(), role);

        String tokenKey = "user:token:" + user.getId();
        redisTemplate.opsForValue().set(tokenKey, token, 24, TimeUnit.HOURS);

        LoginResponse.UserInfo userInfo = new LoginResponse.UserInfo(
                user.getId(),
                user.getUsername(),
                user.getNickname(),
                role
        );

        LoginResponse loginResponse = new LoginResponse(token, userInfo);

        log.info("用户登录成功: userId={}, username={}, nickname={}, role={}",
                 user.getId(), user.getUsername(), user.getNickname(), role);

        return loginResponse;
    }
}
