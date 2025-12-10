package com.company.hr.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
@TableName("person")  // 对应数据库表名
public class Employee {

    @TableId(type = IdType.INPUT)  // 主键，手动输入
    private String id;           // 员工号

    private String passwd;       // 密码
    private Integer authority;   // 权限：0-管理员，1-普通员工
    private String name;         // 姓名
    private String sex;          // 性别：M-男，F-女

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthday;       // 生日

    private String department;   // 部门
    private String job;          // 职务代码
    private String eduLevel;     // 学历代码
    private String specialty;    // 专业
    private String address;      // 地址
    private String tel;          // 电话
    private String email;        // 邮箱
    private String state;        // 状态：T-在职，F-离职
    private String remark;       // 备注

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;     // 创建时间

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;     // 更新时间
}