package com.company.hr.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
@TableName("personnel_change")
public class PersonnelChange {

    @TableId(type = IdType.AUTO)  // 自增主键
    private Long id;            // 记录ID

    private String personId;    // 员工ID
    private String changeCode;  // 变动代码
    private String description; // 描述

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date changeDate;    // 变动日期

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;    // 创建时间
}