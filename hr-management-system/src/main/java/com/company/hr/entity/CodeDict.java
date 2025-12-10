package com.company.hr.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("code_dict")
public class CodeDict {

    @TableId(type = IdType.AUTO)
    private Long id;           // ID

    private String type;       // 类型
    private String code;       // 代码
    private String description;// 描述
    private Integer sortOrder; // 排序
}