package com.springbootAcademy.employee_service.util;

import com.springbootAcademy.employee_service.dto.DepartmentDTO;
import com.springbootAcademy.employee_service.dto.EmployeeDTO;
import com.springbootAcademy.employee_service.dto.OrganizationDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class APIResponseDTO {
     private EmployeeDTO employeeDTO;
     private DepartmentDTO  departmentDTO;
     private OrganizationDTO organizationDTO;
}
