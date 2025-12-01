package com.springbootAcademy.department_service.service;

import com.springbootAcademy.department_service.dto.DepartmentDTO;
import com.springbootAcademy.department_service.entity.Department;

public interface DepartmentService {

    Department saveDepartment(DepartmentDTO departmentDTO);
    DepartmentDTO getDepartmentByCode(String code);
}
