package com.company.hr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HrApplication {
    public static void main(String[] args) {
        SpringApplication.run(HrApplication.class, args);
        System.out.println("人事管理系统启动成功！");
        System.out.println("访问地址：http://localhost:8080");
        System.out.println("管理员账号：admin/123456");
    }
}