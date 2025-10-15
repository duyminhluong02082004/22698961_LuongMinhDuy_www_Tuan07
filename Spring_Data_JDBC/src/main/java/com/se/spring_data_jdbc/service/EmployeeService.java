package com.se.spring_data_jdbc.service;

import com.se.spring_data_jdbc.dto.EmployeeCreateRequestDTO;
import com.se.spring_data_jdbc.dto.EmployeeUpdateRequestDTO;
import com.se.spring_data_jdbc.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    List<Employee> findAll();
    Optional<Employee> findById(String id);
    Employee save(EmployeeCreateRequestDTO employee);
    Employee update(EmployeeUpdateRequestDTO employee);
    void deleteById(String id);
    List<Employee> findByDeptId(String deptId);
    List<Employee> findByEmpNameContainingIgnoreCase(String name);
    List<Employee> findByAge(int age);
    List<Employee> findByAgeBetween(int minAge, int maxAge);
    List<Employee> findBySalary(double salary);
    List<Employee> findBySalaryBetween(Double minSalary, Double maxSalary);
}
