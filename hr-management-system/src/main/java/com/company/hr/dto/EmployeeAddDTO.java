package com.company.hr.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import java.util.Date;

@Data
public class EmployeeAddDTO {

    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotBlank(message = "性别不能为空")
    private String sex;

    private Date birthday;       // 生日
    private String department;   // 部门
    private String job;          // 职务
    private String eduLevel;     // 学历
    private String specialty;    // 专业
    private String address;      // 地址
    private String tel;          // 电话
    private String email;        // 邮箱
    private String remark;       // 备注
}