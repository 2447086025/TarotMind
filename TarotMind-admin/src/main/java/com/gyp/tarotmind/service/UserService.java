package com.gyp.tarotmind.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gyp.tarotmind.pojo.LoginResponse;
import com.gyp.tarotmind.pojo.User;

public interface UserService extends IService<User> {

    void registerByEmail(String email, String password, String nickname, String code);

    LoginResponse login(String email, String password, String code);
}
