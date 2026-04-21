package com.example.bai1.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.restaurant.bai1")
public class AppConfig {
    // Không cần cấu hình ViewResolver vì bài này dùng @ResponseBody trả về String
}