package com.company.hr.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("department")
public class Department {

    @TableId(type = IdType.INPUT)
    private String id;      // 部门编号

    private String name;    // 部门名称
    private String manager; // 部门经理
    private String intro;   // 简介
}