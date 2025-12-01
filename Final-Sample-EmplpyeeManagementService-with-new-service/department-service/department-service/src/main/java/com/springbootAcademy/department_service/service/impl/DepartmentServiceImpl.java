package com.springbootAcademy.department_service.service.impl;

import com.springbootAcademy.department_service.dto.DepartmentDTO;
import com.springbootAcademy.department_service.entity.Department;
import com.springbootAcademy.department_service.repository.DepartmentRepository;
import com.springbootAcademy.department_service.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public Department saveDepartment(DepartmentDTO departmentDTO) {
        Department department = new Department(
                departmentDTO.getId(),
                departmentDTO.getDepartmentName(),
                departmentDTO.getDepartmentDescription(),
                departmentDTO.getDepartmentCode()
        );

        Department saved = departmentRepository.save(department);

        return saved;
    }

    @Override
    public DepartmentDTO getDepartmentByCode(String code) {
        Department byDepartmentCode = departmentRepository.findByDepartmentCode(code);

        return new DepartmentDTO(
                byDepartmentCode.getId(),
                byDepartmentCode.getDepartmentName(),
                byDepartmentCode.getDepartmentDescription(),
                byDepartmentCode.getDepartmentCode()
        );
    }
}
