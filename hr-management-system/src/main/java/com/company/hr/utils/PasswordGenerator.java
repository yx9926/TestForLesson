package com.company.hr.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "123456";  // 你要加密的密码
        String encodedPassword = encoder.encode(rawPassword);

        System.out.println("原始密码: " + rawPassword);
        System.out.println("加密后的密码: " + encodedPassword);

        // 生成SQL更新语句
        System.out.println("\nSQL更新语句:");
        System.out.println("UPDATE person SET passwd = '" + encodedPassword + "' WHERE id = 'admin';");
    }
}