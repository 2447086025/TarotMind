package com.gyp.tarotmind.service;

public interface EmailService {

    void sendVerificationCode(String toEmail, String code);
}
