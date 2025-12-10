package com.company.hr.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class LoginDTO {

    @NotBlank(message = "员工号不能为空")
    private String employeeId;

    @NotBlank(message = "密码不能为空")
    private String password;
}