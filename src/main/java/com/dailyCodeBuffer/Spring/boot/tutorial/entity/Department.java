package com.dailyCodeBuffer.Spring.boot.tutorial.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "department_id")
    private Long departmentId;

    @NotBlank(message = "Department name cannot be blank")
    @Column(name = "department_name")
    private String departmentName;

    @Column(name = "department_code")
    private String departmentCode;
}
