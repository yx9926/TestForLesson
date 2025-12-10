package com.company.hr.service;

import com.company.hr.entity.Department;
import java.util.List;

public interface DepartmentService {

    // 获取所有部门
    List<Department> getAllDepartments();

    // 添加部门
    boolean addDepartment(Department department);

    // 修改部门
    boolean updateDepartment(Department department);

    // 删除部门
    boolean deleteDepartment(String id);
}