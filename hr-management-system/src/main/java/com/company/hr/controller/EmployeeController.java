package com.company.hr.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.company.hr.dto.EmployeeAddDTO;
import com.company.hr.dto.EmployeeQueryDTO;
import com.company.hr.entity.Employee;
import com.company.hr.service.EmployeeService;
import com.company.hr.vo.EmployeeVO;
import com.company.hr.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/employee")
@Validated
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * 添加新员工
     */
    @PostMapping
    public Result<String> addEmployee(@Valid @RequestBody EmployeeAddDTO dto) {
        try {
            String employeeId = employeeService.addEmployee(dto);
            return Result.success(employeeId, "员工添加成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 修改员工信息
     */
    @PutMapping
    public Result<Void> updateEmployee(@RequestBody Employee employee) {
        try {
            boolean success = employeeService.updateEmployee(employee);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除员工（离职）
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteEmployee(@PathVariable String id) {
        try {
            boolean success = employeeService.deleteEmployee(id);
            return success ? Result.success("操作成功") : Result.error("操作失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询员工详情
     */
    @GetMapping("/{id}")
    public Result<EmployeeVO> getEmployee(@PathVariable String id) {
        try {
            EmployeeVO employee = employeeService.getEmployeeById(id);
            return employee != null ? Result.success(employee) : Result.error("员工不存在");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 分页查询员工列表
     */
    @GetMapping("/page")
    public Result<IPage<EmployeeVO>> getEmployeePage(EmployeeQueryDTO query) {
        try {
            IPage<EmployeeVO> page = employeeService.getEmployeePage(query);
            return Result.success(page);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 修改密码
     */
    @PostMapping("/change-password")
    public Result<Void> changePassword(
            @RequestParam String oldPassword,
            @RequestParam String newPassword,
            @RequestHeader("Authorization") String token) {
        try {
            String employeeId = com.company.hr.utils.JwtUtil.getEmployeeId(token);
            boolean success = employeeService.changePassword(employeeId, oldPassword, newPassword);
            return success ? Result.success("密码修改成功") : Result.error("密码修改失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 重置密码
     */
    @PostMapping("/reset-password/{id}")
    public Result<Void> resetPassword(@PathVariable String id) {
        try {
            boolean success = employeeService.resetPassword(id);
            return success ? Result.success("密码重置成功") : Result.error("密码重置失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}