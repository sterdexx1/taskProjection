package com.project.taskProjection.service;

import com.project.taskProjection.entity.Department;
import com.project.taskProjection.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Optional<Department> getDepartmentById(Integer id) {
        return departmentRepository.findById(id);
    }

    public void addNewDepartment(Department department) {
        departmentRepository.save(department);
    }

    public void updateDepartment(Department department) {
        if (departmentRepository.existsById(department.getId())){
            departmentRepository.save(department);
        }
    }

    public void deleteDepartment(Integer id) {
        departmentRepository.deleteById(id);
    }
}
