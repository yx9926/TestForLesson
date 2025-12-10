package com.company.hr.controller;

import com.company.hr.dto.LoginDTO;
import com.company.hr.service.EmployeeService;
import com.company.hr.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * 员工登录
     */
    @PostMapping("/login")
    public Result<String> login(@Valid @RequestBody LoginDTO dto) {
        try {
            String token = employeeService.login(dto.getEmployeeId(), dto.getPassword());
            return Result.success(token, "登录成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/userinfo")
    public Result<Object> getUserInfo(@RequestHeader("Authorization") String token) {
        try {
            // 从token中解析用户ID
            String employeeId = com.company.hr.utils.JwtUtil.getEmployeeId(token);

            // 查询用户信息
            Object userInfo = employeeService.getEmployeeById(employeeId);
            return Result.success(userInfo);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}