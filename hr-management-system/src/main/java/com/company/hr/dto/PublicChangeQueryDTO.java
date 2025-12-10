package com.company.hr.dto;

import lombok.Data;

@Data
public class PublicChangeQueryDTO {
    private String personName;       // 员工姓名
    private String department;       // 部门
    private String changeCode;       // 变动类型
    private String startDate;        // 开始日期
    private String endDate;          // 结束日期
    private Integer pageNum = 1;     // 当前页
    private Integer pageSize = 10;   // 每页大小
}