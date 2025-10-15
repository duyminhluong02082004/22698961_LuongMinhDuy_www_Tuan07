package com.se.spring_data_jdbc.service;

import com.se.spring_data_jdbc.model.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {
    List<Department> findAll();
    Department save(Department department);
    void deleteById(String id);
}
