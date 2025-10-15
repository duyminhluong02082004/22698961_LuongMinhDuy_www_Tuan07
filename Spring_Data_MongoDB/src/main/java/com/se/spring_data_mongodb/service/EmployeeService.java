package com.se.spring_data_mongodb.service;

import com.se.spring_data_mongodb.dto.request.EmployeeCreateRequestDTO;
import com.se.spring_data_mongodb.dto.request.EmployeeUpdateRequestDTO;
import com.se.spring_data_mongodb.dto.response.EmployeeResponseDTO;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    List<EmployeeResponseDTO> findAll();
    Optional<EmployeeResponseDTO> findByEmpId(String id);
    EmployeeResponseDTO save(EmployeeCreateRequestDTO employee);
    EmployeeResponseDTO update(EmployeeUpdateRequestDTO employee);
    void deleteById(String id);
    List<EmployeeResponseDTO> findByDeptId(String deptId);
    List<EmployeeResponseDTO> findByEmpNameContainingIgnoreCase(String name);
    List<EmployeeResponseDTO> findByAge(int age);
    List<EmployeeResponseDTO> findBySalary(Double salary);
}