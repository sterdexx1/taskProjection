package com.project.taskProjection.repository;

import com.project.taskProjection.entity.Employee;
import com.project.taskProjection.projection.EmployeeProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<EmployeeProjection> getAllBy();
}
