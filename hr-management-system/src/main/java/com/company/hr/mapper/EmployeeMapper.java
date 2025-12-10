package com.company.hr.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.company.hr.entity.Employee;
import com.company.hr.dto.EmployeeQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {

    // 自定义分页查询方法
    IPage<Employee> selectEmployeePage(IPage<Employee> page, @Param("query") EmployeeQueryDTO query);
}