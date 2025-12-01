package com.springbootAcademy.department_service.repository;

import com.springbootAcademy.department_service.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    @Query(value = "SELECT  * FROM department WHERE department_code =:code",nativeQuery = true)
    Department findByDepartmentCode(@Param("code") String code);
}
