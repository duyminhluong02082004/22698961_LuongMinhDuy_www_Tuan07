package com.se.spring_data_jdbc.service.impl;

import com.se.spring_data_jdbc.model.Department;
import com.se.spring_data_jdbc.repository.DepartmentRepository;
import com.se.spring_data_jdbc.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<Department> findAll() {
        return (List<Department>) departmentRepository.findAll();
    }

    @Override
    public Department save(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public void deleteById(String id) {
        departmentRepository.deleteById(id);
    }
}
