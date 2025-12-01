    package com.springbootAcademy.department_service.entity;

    import jakarta.persistence.*;
    import lombok.*;

    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Entity
    @Table(name="department")
    public class Department {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String departmentName;
        private String departmentDescription;
        private String departmentCode;
    }
