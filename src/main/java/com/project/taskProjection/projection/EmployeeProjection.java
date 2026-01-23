package com.project.taskProjection.projection;


import org.springframework.beans.factory.annotation.Value;

public interface EmployeeProjection {
    @Value("#{target.name + ' ' + target.surname}")
    String getFullName();
    @Value("#{target.position}")
    String getPosition();
    @Value("#{target.department.name}")
    String getDepartmentName();
}
