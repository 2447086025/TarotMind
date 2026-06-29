package com.gyp.tarotmind;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.gyp.tarotmind.mapper")
public class TarotMindApplication {

    public static void main(String[] args) {
        SpringApplication.run(TarotMindApplication.class, args);
        System.out.println("====================================");
        System.out.println("   TarotMind 系统启动成功！");
        System.out.println("   访问地址: http://localhost:8866/api");
        System.out.println("   接口文档: http://localhost:8866/api/doc.html");
        System.out.println("====================================");
    }
}
