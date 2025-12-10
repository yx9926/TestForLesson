package com.company.hr.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.company.hr.dto.EmployeeAddDTO;
import com.company.hr.dto.EmployeeQueryDTO;
import com.company.hr.entity.Employee;
import com.company.hr.mapper.EmployeeMapper;
import com.company.hr.service.EmployeeService;
import com.company.hr.utils.JwtUtil;
import com.company.hr.utils.PasswordUtil;
import com.company.hr.vo.EmployeeVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.UUID;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee>
        implements EmployeeService {

    @Override
    public String login(String employeeId, String password) {
        // 查询员工
        Employee employee = this.getById(employeeId);
        if (employee == null) {
            throw new RuntimeException("员工号不存在");
        }

        // 验证密码
        if (!PasswordUtil.matches(password, employee.getPasswd())) {
            throw new RuntimeException("密码错误");
        }

        // 验证状态
        if (!"T".equals(employee.getState())) {
            throw new RuntimeException("该员工已离职");
        }

        // 生成JWT Token
        return JwtUtil.generateToken(employeeId, employee.getAuthority());
    }

    @Override
    @Transactional
    public String addEmployee(EmployeeAddDTO dto) {
        // 生成员工号（简单示例：年份+部门+随机数）
        String year = String.valueOf(new Date().getYear() + 1900).substring(2);
        String deptCode = dto.getDepartment();
        String randomNum = UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        String employeeId = year + deptCode + randomNum;

        // 创建员工对象
        Employee employee = new Employee();
        BeanUtils.copyProperties(dto, employee);
        employee.setId(employeeId);
        employee.setPasswd(PasswordUtil.encode("123456")); // 默认密码
        employee.setAuthority(1); // 普通员工权限
        employee.setState("T");   // 在职状态
        employee.setCreateTime(new Date());
        employee.setUpdateTime(new Date());

        // 保存到数据库
        boolean success = this.save(employee);
        if (!success) {
            throw new RuntimeException("添加员工失败");
        }

        return employeeId;
    }

    @Override
    public boolean updateEmployee(Employee employee) {
        employee.setUpdateTime(new Date());
        return this.updateById(employee);
    }

    @Override
    public boolean deleteEmployee(String employeeId) {
        Employee employee = this.getById(employeeId);
        if (employee == null) {
            throw new RuntimeException("员工不存在");
        }

        // 逻辑删除：将状态改为离职
        employee.setState("F");
        employee.setUpdateTime(new Date());
        return this.updateById(employee);
    }

    @Override
    public EmployeeVO getEmployeeById(String employeeId) {
        Employee employee = this.getById(employeeId);
        if (employee == null) {
            return null;
        }

        EmployeeVO vo = new EmployeeVO();
        BeanUtils.copyProperties(employee, vo);
        return vo;
    }

    @Override
    public IPage<EmployeeVO> getEmployeePage(EmployeeQueryDTO query) {
        // 创建分页对象
        Page<Employee> page = new Page<>(query.getPageNum(), query.getPageSize());

        // 执行分页查询
        IPage<Employee> employeePage = this.baseMapper.selectEmployeePage(page, query);

        // 转换为VO
        return employeePage.convert(employee -> {
            EmployeeVO vo = new EmployeeVO();
            BeanUtils.copyProperties(employee, vo);
            return vo;
        });
    }

    @Override
    public boolean changePassword(String employeeId, String oldPassword, String newPassword) {
        Employee employee = this.getById(employeeId);
        if (employee == null) {
            throw new RuntimeException("员工不存在");
        }

        // 验证原密码
        if (!PasswordUtil.matches(oldPassword, employee.getPasswd())) {
            throw new RuntimeException("原密码错误");
        }

        // 更新密码
        employee.setPasswd(PasswordUtil.encode(newPassword));
        employee.setUpdateTime(new Date());
        return this.updateById(employee);
    }

    @Override
    public boolean resetPassword(String employeeId) {
        Employee employee = this.getById(employeeId);
        if (employee == null) {
            throw new RuntimeException("员工不存在");
        }

        // 重置为默认密码
        employee.setPasswd(PasswordUtil.encode("123456"));
        employee.setUpdateTime(new Date());
        return this.updateById(employee);
    }
}