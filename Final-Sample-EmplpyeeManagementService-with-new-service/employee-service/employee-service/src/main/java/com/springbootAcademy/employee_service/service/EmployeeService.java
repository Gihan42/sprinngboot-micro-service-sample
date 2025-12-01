package com.springbootAcademy.employee_service.service;

import com.springbootAcademy.employee_service.dto.EmployeeDTO;
import com.springbootAcademy.employee_service.util.APIResponseDTO;

public interface EmployeeService {
    EmployeeDTO saveEmployee(EmployeeDTO employeeDTO);
    APIResponseDTO getEmployeeById(Long id);
}
