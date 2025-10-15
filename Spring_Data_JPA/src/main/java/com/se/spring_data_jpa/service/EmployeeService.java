package com.se.spring_data_jpa.service;

import com.se.spring_data_jpa.dto.request.EmployeeCreateRequestDTO;
import com.se.spring_data_jpa.dto.request.EmployeeUpdateRequestDTO;
import com.se.spring_data_jpa.dto.response.EmployeeResponseDTO;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    List<EmployeeResponseDTO> findAll();
    Optional<EmployeeResponseDTO> findById(String id);
    EmployeeResponseDTO save(EmployeeCreateRequestDTO employee);
    EmployeeResponseDTO update(EmployeeUpdateRequestDTO employee);
    void deleteById(String id);
    List<EmployeeResponseDTO> findByDeptId(String deptId);
    List<EmployeeResponseDTO> findByEmpNameContainingIgnoreCase(String name);
    List<EmployeeResponseDTO> findByAge(int age);
    List<EmployeeResponseDTO> findByAgeBetween(int minAge, int maxAge);
    List<EmployeeResponseDTO> findBySalary(Double salary);
    List<EmployeeResponseDTO> findBySalaryBetween(Double minSalary, Double maxSalary);
}