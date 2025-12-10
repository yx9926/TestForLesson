package com.company.hr.controller;

import com.company.hr.entity.Department;
import com.company.hr.service.DepartmentService;
import com.company.hr.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    /**
     * 获取所有部门
     */
    @GetMapping
    public Result<List<Department>> getAllDepartments() {
        try {
            List<Department> departments = departmentService.getAllDepartments();
            return Result.success(departments);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 添加部门
     */
    @PostMapping
    public Result<Void> addDepartment(@RequestBody Department department) {
        try {
            boolean success = departmentService.addDepartment(department);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 修改部门
     */
    @PutMapping
    public Result<Void> updateDepartment(@RequestBody Department department) {
        try {
            boolean success = departmentService.updateDepartment(department);
            return success ? Result.success("修改成功") : Result.error("修改失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除部门
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteDepartment(@PathVariable String id) {
        try {
            boolean success = departmentService.deleteDepartment(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}