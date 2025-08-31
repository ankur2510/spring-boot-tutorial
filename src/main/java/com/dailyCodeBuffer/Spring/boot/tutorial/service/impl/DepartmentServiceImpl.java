package com.dailyCodeBuffer.Spring.boot.tutorial.service.impl;

import com.dailyCodeBuffer.Spring.boot.tutorial.entity.Department;
import com.dailyCodeBuffer.Spring.boot.tutorial.error.DepartmentNotFoundException;
import com.dailyCodeBuffer.Spring.boot.tutorial.repository.DepartmentRepository;
import com.dailyCodeBuffer.Spring.boot.tutorial.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService{



    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }
    @Override
    public List<Department> fetchDepartmentList() {
        return departmentRepository.findAll();
    }
    @Override
    public Department fetchDepartmentById(Long departmentId) throws DepartmentNotFoundException {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + departmentId));
    }
    @Override
    public void deleteDepartmentById(Long departmentId) {
        departmentRepository.deleteById(departmentId);
    }
    @Override
    public Department updateDepartment(Long departmentId, Department department) {
        Optional<Department> depDB = departmentRepository.findById(departmentId);
        if (depDB.isPresent()) {
            Department dep = depDB.get();
            if (department.getDepartmentName() != null && !department.getDepartmentName().isEmpty()) {
                dep.setDepartmentName(department.getDepartmentName());
            }
            if (department.getDepartmentCode() != null && !department.getDepartmentCode().isEmpty()) {
                dep.setDepartmentCode(department.getDepartmentCode());
            }
            return departmentRepository.save(dep);
        } else {
            return null;
        }
    }
@Override
public Department fetchDepartmentByName(String departmentName) {
    return departmentRepository.findByDepartmentNameIgnoreCase(departmentName);
}
}
