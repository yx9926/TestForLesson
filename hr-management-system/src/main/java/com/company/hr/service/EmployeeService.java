package com.company.hr.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.company.hr.dto.EmployeeAddDTO;
import com.company.hr.dto.EmployeeQueryDTO;
import com.company.hr.entity.Employee;
import com.company.hr.vo.EmployeeVO;

public interface EmployeeService {

    // 员工登录
    String login(String employeeId, String password);

    // 添加新员工
    String addEmployee(EmployeeAddDTO dto);

    // 修改员工信息
    boolean updateEmployee(Employee employee);

    // 删除员工
    boolean deleteEmployee(String employeeId);

    // 查询员工详情
    EmployeeVO getEmployeeById(String employeeId);

    // 分页查询员工列表
    IPage<EmployeeVO> getEmployeePage(EmployeeQueryDTO query);

    // 修改密码
    boolean changePassword(String employeeId, String oldPassword, String newPassword);

    // 重置密码
    boolean resetPassword(String employeeId);
}