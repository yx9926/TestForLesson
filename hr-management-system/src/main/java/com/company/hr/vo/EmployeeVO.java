package com.company.hr.vo;

import lombok.Data;
import java.util.Date;

@Data
public class EmployeeVO {
    private String id;           // 员工号
    private Integer authority;   // 权限
    private String name;         // 姓名
    private String sex;          // 性别
    private Date birthday;       // 生日
    private String department;   // 部门
    private String departmentName; // 部门名称
    private String job;          // 职务代码
    private String jobName;      // 职务名称
    private String eduLevel;     // 学历代码
    private String eduName;      // 学历名称
    private String specialty;    // 专业
    private String address;      // 地址
    private String tel;          // 电话
    private String email;        // 邮箱
    private String state;        // 状态
    private String remark;       // 备注
}