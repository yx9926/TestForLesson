package com.company.hr.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class PublicChangeDTO {
    private Long id;                  // 记录ID
    private String personId;         // 员工号
    private String personName;       // 员工姓名
    private String department;       // 部门
    private String changeCode;       // 变动代码
    private String changeName;       // 变动类型名称
    private String description;      // 描述

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date changeDate;         // 变动日期

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;         // 创建时间
}