package com.company.hr.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.company.hr.entity.Department;
import com.company.hr.mapper.DepartmentMapper;
import com.company.hr.service.DepartmentService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department>
        implements DepartmentService {

    @Override
    public List<Department> getAllDepartments() {
        return this.list();
    }

    @Override
    public boolean addDepartment(Department department) {
        return this.save(department);
    }

    @Override
    public boolean updateDepartment(Department department) {
        return this.updateById(department);
    }

    @Override
    public boolean deleteDepartment(String id) {
        return this.removeById(id);
    }
}