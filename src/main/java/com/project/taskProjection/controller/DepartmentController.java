package com.project.taskProjection.controller;

import com.project.taskProjection.entity.Department;
import com.project.taskProjection.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return new ResponseEntity<>(departmentService.getAllDepartments(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Department>> getDepartmentById(@PathVariable Integer id){
        return new ResponseEntity<>(departmentService.getDepartmentById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> addNewDepartment(@RequestBody Department department){
        departmentService.addNewDepartment(department);
        return new ResponseEntity<>("New department is added",HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<String> updateDepartment(@RequestBody Department department){
        departmentService.updateDepartment(department);
        return new ResponseEntity<>("New department is updated",HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Integer id){
        departmentService.deleteDepartment(id);
        return new ResponseEntity<>("New department is deleted",HttpStatus.OK);
    }
}
