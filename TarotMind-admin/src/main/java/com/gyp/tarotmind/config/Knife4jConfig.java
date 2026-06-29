package com.gyp.tarotmind.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("TarotMind 塔罗牌智能决策辅助系统")
                        .description("基于 AI 与塔罗牌分析的智能决策辅助系统 API 文档")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("GYP")
                                .email("gyp@example.com")));
    }
}
