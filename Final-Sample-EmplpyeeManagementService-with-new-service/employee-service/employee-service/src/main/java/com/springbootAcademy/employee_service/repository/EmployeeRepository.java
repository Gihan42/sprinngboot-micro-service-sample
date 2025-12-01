package com.springbootAcademy.employee_service.repository;

import com.springbootAcademy.employee_service.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    @Query(value = "SELECT * FROM employee WHERE id=:id",nativeQuery = true)
    Employee findByEmployeeId(@Param("id") Long id);
}
