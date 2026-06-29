package com.gyp.tarotmind.service;

public interface VerifyCodeService {

    String generateAndSendCode(String email);

    boolean verifyCode(String email, String code);
}
