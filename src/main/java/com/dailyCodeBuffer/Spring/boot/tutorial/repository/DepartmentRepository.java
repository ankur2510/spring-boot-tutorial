package com.dailyCodeBuffer.Spring.boot.tutorial.repository;

import com.dailyCodeBuffer.Spring.boot.tutorial.entity.Department;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
//https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Department findByDepartmentNameIgnoreCase(String departmentName);


    @Modifying
    @Transactional
    @Query("UPDATE Department d SET d.departmentName = :name,  d.departmentCode = :code WHERE d.departmentId = :id")
    int updateDepartmentById(@Param("id") Long id,
                             @Param("name") String name,
                             @Param("code") String code);
}
