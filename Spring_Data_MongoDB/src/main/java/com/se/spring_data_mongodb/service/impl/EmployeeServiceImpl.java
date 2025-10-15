package com.se.spring_data_mongodb.service.impl;

import com.se.spring_data_mongodb.dto.request.EmployeeCreateRequestDTO;
import com.se.spring_data_mongodb.dto.request.EmployeeUpdateRequestDTO;
import com.se.spring_data_mongodb.dto.response.EmployeeResponseDTO;
import com.se.spring_data_mongodb.model.Employee;
import com.se.spring_data_mongodb.repository.DepartmentRepository;
import com.se.spring_data_mongodb.repository.EmployeeRepository;
import com.se.spring_data_mongodb.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private ModelMapper modelMapper;

    private EmployeeResponseDTO mapToDTO(Employee employee) {
        return modelMapper.map(employee, EmployeeResponseDTO.class);
    }

    @Override
    public List<EmployeeResponseDTO> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public Optional<EmployeeResponseDTO> findByEmpId(String id) {
        return employeeRepository.findByEmpId(id)
                .map(this::mapToDTO);
    }

    @Override
    public EmployeeResponseDTO save(EmployeeCreateRequestDTO employee) {
        departmentRepository.findById(employee.getDeptId())
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + employee.getDeptId()));
        Employee emp = modelMapper.map(employee, Employee.class);
        emp.setEmpId(String.format("E%03d", employeeRepository.count() + 1));
        Employee savedEmp = employeeRepository.save(emp);
        return mapToDTO(savedEmp);
    }

    @Override
    public EmployeeResponseDTO update(EmployeeUpdateRequestDTO employee) {
        Employee emp = employeeRepository.findById(employee.getEmpId())
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employee.getEmpId()));
        departmentRepository.findById(employee.getDeptId())
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + employee.getDeptId()));
        modelMapper.map(employee, emp);
        Employee updatedEmp = employeeRepository.save(emp);
        return mapToDTO(updatedEmp);
    }

    @Override
    public void deleteById(String id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<EmployeeResponseDTO> findByDeptId(String deptId) {
        return employeeRepository.findByDeptId(deptId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<EmployeeResponseDTO> findByEmpNameContainingIgnoreCase(String name) {
        return employeeRepository.findByEmpNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<EmployeeResponseDTO> findByAge(int age) {
        return employeeRepository.findByAge(age)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<EmployeeResponseDTO> findBySalary(Double salary) {
        return employeeRepository.findBySalary(salary)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }
}