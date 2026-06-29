package com.gyp.tarotmind.service.impl;

import com.gyp.tarotmind.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Slf4j
@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @org.springframework.beans.factory.annotation.Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void sendVerificationCode(String toEmail, String code) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(toEmail);
            helper.setSubject("✨ TarotMind - 神秘验证码已送达 ✨");
            helper.setText(buildHtmlContent(code), true);

            mailSender.send(message);
            log.info("验证码邮件发送成功: {}", toEmail);
        } catch (Exception e) {
            log.error("验证码邮件发送失败: {}", toEmail, e);
            throw new RuntimeException("验证码邮件发送失败，请检查邮箱地址是否正确");
        }
    }

    private String buildHtmlContent(String code) {
        return "<!DOCTYPE html>" +
                "<html lang='zh-CN'>" +
                "<head>" +
                "    <meta charset='UTF-8'>" +
                "    <meta name='viewport' content='width=device-width, initial-scale=1.0, maximum-scale=5.0, user-scalable=yes'>" +
                "    <style>" +
                "        * {" +
                "            margin: 0;" +
                "            padding: 0;" +
                "            box-sizing: border-box;" +
                "        }" +
                "" +
                "        html {" +
                "            font-size: calc(100vw / 375 * 16);" +
                "            -webkit-text-size-adjust: 100%;" +
                "        }" +
                "" +
                "        body {" +
                "            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', sans-serif;" +
                "            background: linear-gradient(135deg, #1a0533 0%, #0d001a 50%, #1a0a2e 100%);" +
                "            min-height: 100vh;" +
                "            min-height: 100dvh;" +
                "            padding: clamp(8px, 3vw, 20px);" +
                "            display: flex;" +
                "            justify-content: center;" +
                "            align-items: flex-start;" +
                "            -webkit-font-smoothing: antialiased;" +
                "            -moz-osx-font-smoothing: grayscale;" +
                "            line-height: 1.6;" +
                "        }" +
                "" +
                "        .container {" +
                "            width: 100%;" +
                "            max-width: 600px;" +
                "            margin: clamp(10px, 2vh, 30px) auto;" +
                "            background: rgba(26, 5, 51, 0.95);" +
                "            border-radius: clamp(12px, 2.5vw, 20px);" +
                "            border: 2px solid rgba(138, 43, 226, 0.3);" +
                "            box-shadow: 0 0 clamp(20px, 4vw, 40px) rgba(138, 43, 226, 0.3);" +
                "            overflow: hidden;" +
                "            position: relative;" +
                "            display: flex;" +
                "            flex-direction: column;" +
                "        }" +
                "" +
                "        .stars {" +
                "            position: absolute;" +
                "            top: 0;" +
                "            left: 0;" +
                "            width: 100%;" +
                "            height: 100%;" +
                "            background-image:" +
                "                radial-gradient(clamp(1px, 0.3vw, 2px) clamp(1px, 0.3vw, 2px) at 10% 15%, rgba(255,255,255,0.7), transparent)," +
                "                radial-gradient(clamp(1px, 0.3vw, 2px) clamp(1px, 0.3vw, 2px) at 25% 35%, rgba(255,255,255,0.5), transparent)," +
                "                radial-gradient(clamp(1px, 0.3vw, 2px) clamp(1px, 0.3vw, 2px) at 55% 20%, rgba(255,255,255,0.6), transparent)," +
                "                radial-gradient(clamp(1px, 0.3vw, 2px) clamp(1px, 0.3vw, 2px) at 80% 55%, rgba(255,255,255,0.4), transparent)," +
                "                radial-gradient(clamp(1px, 0.3vw, 2px) clamp(1px, 0.3vw, 2px) at 95% 30%, rgba(255,255,255,0.5), transparent);" +
                "            background-size: 100% 100%;" +
                "            animation: twinkle 4s ease-in-out infinite;" +
                "            opacity: 0.45;" +
                "            pointer-events: none;" +
                "            z-index: 0;" +
                "        }" +
                "" +
                "        @keyframes twinkle {" +
                "            0%, 100% { opacity: 0.35; }" +
                "            50% { opacity: 0.7; }" +
                "        }" +
                "" +
                "        .header {" +
                "            text-align: center;" +
                "            padding: clamp(24px, 5vw, 40px) clamp(16px, 4vw, 30px) clamp(12px, 3vw, 20px);" +
                "            position: relative;" +
                "            z-index: 1;" +
                "            flex-shrink: 0;" +
                "        }" +
                "" +
                "        .tarot-symbol {" +
                "            font-size: clamp(20px, 6vw, 32px);" +
                "            margin-bottom: clamp(8px, 2.5vw, 14px);" +
                "            letter-spacing: clamp(4px, 2vw, 10px);" +
                "            line-height: 1.2;" +
                "        }" +
                "" +
                "        .logo {" +
                "            font-size: clamp(26px, 9vw, 42px);" +
                "            font-weight: bold;" +
                "            background: linear-gradient(135deg, #da70d6, #9370db, #ba55d3);" +
                "            -webkit-background-clip: text;" +
                "            -webkit-text-fill-color: transparent;" +
                "            background-clip: text;" +
                "            letter-spacing: clamp(1px, 0.5vw, 3px);" +
                "            margin-bottom: clamp(6px, 1.5vw, 10px);" +
                "            line-height: 1.3;" +
                "        }" +
                "" +
                "        .subtitle {" +
                "            color: #b19cd9;" +
                "            font-size: clamp(12px, 3.8vw, 16px);" +
                "            font-style: italic;" +
                "            letter-spacing: clamp(0.5px, 0.3vw, 2px);" +
                "            line-height: 1.4;" +
                "        }" +
                "" +
                "        .content {" +
                "            padding: clamp(12px, 3.5vw, 22px) clamp(18px, 5vw, 35px) clamp(18px, 4.5vw, 28px);" +
                "            position: relative;" +
                "            z-index: 1;" +
                "            flex: 1 1 auto;" +
                "            display: flex;" +
                "            flex-direction: column;" +
                "        }" +
                "" +
                "        .message {" +
                "            color: #e6e6fa;" +
                "            font-size: clamp(13px, 3.8vw, 16px);" +
                "            line-height: clamp(1.5, 4vw, 1.8);" +
                "            text-align: center;" +
                "            margin-bottom: clamp(16px, 4vw, 24px);" +
                "        }" +
                "" +
                "        .code-container {" +
                "            background: linear-gradient(135deg, rgba(138, 43, 226, 0.15), rgba(75, 0, 130, 0.25));" +
                "            border: 2px solid rgba(186, 85, 211, 0.4);" +
                "            border-radius: clamp(10px, 2.5vw, 15px);" +
                "            padding: clamp(16px, 4.5vw, 26px) clamp(12px, 3.5vw, 20px);" +
                "            margin: clamp(16px, 4vw, 24px) 0;" +
                "            position: relative;" +
                "            box-shadow: 0 0 clamp(12px, 3vw, 20px) rgba(186, 85, 211, 0.3);" +
                "            flex-shrink: 0;" +
                "        }" +
                "" +
                "        .code-label {" +
                "            color: #dda0dd;" +
                "            font-size: clamp(11px, 3.2vw, 14px);" +
                "            text-align: center;" +
                "            margin-bottom: clamp(10px, 2.5vw, 14px);" +
                "            letter-spacing: clamp(0.5px, 0.25vw, 1.5px);" +
                "            line-height: 1.3;" +
                "        }" +
                "" +
                "        .code-wrapper {" +
                "            width: 100%;" +
                "            overflow-x: auto;" +
                "            overflow-y: hidden;" +
                "            -webkit-overflow-scrolling: touch;" +
                "            text-align: center;" +
                "            padding: clamp(4px, 1vw, 8px) 0;" +
                "        }" +
                "" +
                "        .code {" +
                "            font-size: clamp(22px, 8.5vw, 38px);" +
                "            font-weight: bold;" +
                "            color: #ffffff;" +
                "            text-align: center;" +
                "            letter-spacing: clamp(3px, 1.5vw, 8px);" +
                "            text-shadow: 0 0 clamp(12px, 3vw, 18px) rgba(255, 215, 0, 0.8), 0 0 clamp(20px, 5vw, 30px) rgba(255, 105, 180, 0.6);" +
                "            font-family: 'Courier New', Consolas, monospace;" +
                "            animation: glow 2s ease-in-out infinite alternate;" +
                "            word-break: keep-all;" +
                "            white-space: nowrap;" +
                "            display: inline-block;" +
                "            line-height: 1.2;" +
                "            min-width: -webkit-min-content;" +
                "            min-width: -moz-min-content;" +
                "            min-width: min-content;" +
                "        }" +
                "" +
                "        @keyframes glow {" +
                "            from {" +
                "                text-shadow: 0 0 clamp(12px, 3vw, 18px) rgba(255, 215, 0, 0.8), 0 0 clamp(20px, 5vw, 30px) rgba(255, 105, 180, 0.6);" +
                "            }" +
                "            to {" +
                "                text-shadow: 0 0 clamp(18px, 4.5vw, 25px) rgba(255, 215, 0, 1), 0 0 clamp(35px, 8vw, 50px) rgba(255, 105, 180, 0.9), 0 0 clamp(45px, 10vw, 65px) rgba(138, 43, 226, 0.7);" +
                "            }" +
                "        }" +
                "" +
                "        .divider {" +
                "            height: 1px;" +
                "            background: linear-gradient(90deg, transparent, rgba(186, 85, 211, 0.5), transparent);" +
                "            margin: clamp(16px, 4vw, 24px) 0;" +
                "            flex-shrink: 0;" +
                "        }" +
                "" +
                "        .info {" +
                "            color: #b19cd9;" +
                "            font-size: clamp(11px, 3.2vw, 14px);" +
                "            line-height: clamp(1.6, 4vw, 1.9);" +
                "            text-align: center;" +
                "            flex-shrink: 0;" +
                "        }" +
                "" +
                "        .warning {" +
                "            color: #ff69b4;" +
                "            font-style: italic;" +
                "            margin-top: clamp(10px, 2.5vw, 14px);" +
                "            font-size: clamp(10px, 2.9vw, 13px);" +
                "            line-height: 1.4;" +
                "        }" +
                "" +
                "        .footer {" +
                "            text-align: center;" +
                "            padding: clamp(12px, 3vw, 18px);" +
                "            border-top: 1px solid rgba(138, 43, 226, 0.2);" +
                "            color: #9370db;" +
                "            font-size: clamp(10px, 2.9vw, 13px);" +
                "            position: relative;" +
                "            z-index: 1;" +
                "            flex-shrink: 0;" +
                "            line-height: 1.5;" +
                "        }" +
                "" +
                "        .footer-subtitle {" +
                "            margin-top: clamp(4px, 1.2vw, 8px);" +
                "            font-size: clamp(9px, 2.5vw, 12px);" +
                "            opacity: 0.7;" +
                "            line-height: 1.3;" +
                "        }" +
                "" +
                "        @media screen and (min-width: 769px) {" +
                "            html { font-size: 16px; }" +
                "            .code { font-size: 36px; letter-spacing: 6px; }" +
                "        }" +
                "" +
                "        @media screen and (max-width: 380px) and (orientation: portrait) {" +
                "            .logo { font-size: clamp(22px, 10vw, 28px); }" +
                "            .code { font-size: clamp(18px, 9vw, 26px); letter-spacing: clamp(2px, 1.2vw, 4px); }" +
                "            .tarot-symbol { font-size: clamp(18px, 7vw, 24px); }" +
                "        }" +
                "" +
                "        @media screen and (max-height: 600px) and (orientation: landscape) {" +
                "            .header { padding: clamp(12px, 2.5vw, 20px) clamp(12px, 3vw, 24px); }" +
                "            .tarot-symbol { margin-bottom: clamp(4px, 1.5vw, 8px); }" +
                "            .logo { margin-bottom: clamp(4px, 1vw, 6px); }" +
                "            .content { padding: clamp(8px, 2vw, 14px) clamp(14px, 3.5vw, 24px); }" +
                "            .code-container { padding: clamp(12px, 3vw, 18px) clamp(10px, 2.5vw, 16px); margin: clamp(10px, 2.5vw, 16px) 0; }" +
                "            .footer { padding: clamp(8px, 2vw, 12px); }" +
                "        }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <div class='container'>" +
                "        <div class='stars'></div>" +
                "" +
                "        <div class='header'>" +
                "            <div class='tarot-symbol'>🔮✨🌙</div>" +
                "            <div class='logo'>TarotMind</div>" +
                "            <div class='subtitle'>探索命运的奥秘</div>" +
                "        </div>" +
                "" +
                "        <div class='content'>" +
                "            <div class='message'>" +
                "                尊敬的旅者，<br>命运之轮已为您转动<br>这份神秘的信物将开启您的旅程" +
                "            </div>" +
                "" +
                "            <div class='code-container'>" +
                "                <div class='code-label'>✦ 您的神秘验证码 ✦</div>" +
                "                <div class='code-wrapper'>" +
                "                    <div class='code'>" + code + "</div>" +
                "                </div>" +
                "            </div>" +
                "" +
                "            <div class='divider'></div>" +
                "" +
                "            <div class='info'>" +
                "                ⏳ 验证码有效期：<strong style='color:#dda0dd;'>3 分钟</strong><br>" +
                "                🌟 请在星辰流转之前完成注册<br>" +
                "                🔐 此信物仅限一次使用" +
                "                <div class='warning'>" +
                "                    ✨ 如非本人操作，请忽略此来自命运的信息 ✨" +
                "                </div>" +
                "            </div>" +
                "        </div>" +
                "" +
                "        <div class='footer'>" +
                "            <div>🎴 TarotMind · 塔罗牌智能决策辅助系统</div>" +
                "            <div class='footer-subtitle'>由星辰指引 · 为您揭示未来的可能性</div>" +
                "        </div>" +
                "    </div>" +
                "</body>" +
                "</html>";
    }
}
