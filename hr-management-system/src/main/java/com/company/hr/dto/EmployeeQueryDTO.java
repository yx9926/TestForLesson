package com.company.hr.dto;

import lombok.Data;

@Data
public class EmployeeQueryDTO {
    private String name;        // 姓名
    private String department;  // 部门
    private String state;       // 状态
    private String job;         // 职务
    private String eduLevel;    // 学历
    private Integer pageNum = 1;   // 当前页
    private Integer pageSize = 10; // 每页大小
}