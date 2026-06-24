package com.sleep.helper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SleepHelperApplication {

    public static void main(String[] args) {
        SpringApplication.run(SleepHelperApplication.class, args);
        System.out.println("========================================");
        System.out.println("  睡眠健康管理系统启动成功！");
        System.out.println("  用户端: http://localhost:8080/sleep-helper/");
        System.out.println("  管理端: http://localhost:8080/sleep-helper/admin/login");
        System.out.println("========================================");
    }
}
