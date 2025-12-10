package com.company.hr.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, 人事管理系统已启动！";
    }

    @GetMapping("/status")
    public String status() {
        return "系统运行正常！";
    }
}