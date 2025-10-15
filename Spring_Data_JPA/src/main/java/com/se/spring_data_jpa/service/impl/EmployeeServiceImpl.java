package com.se.spring_data_jpa.service.impl;

import com.se.spring_data_jpa.dto.request.EmployeeCreateRequestDTO;
import com.se.spring_data_jpa.dto.request.EmployeeUpdateRequestDTO;
import com.se.spring_data_jpa.dto.response.EmployeeResponseDTO;
import com.se.spring_data_jpa.model.Employee;
import com.se.spring_data_jpa.repository.DepartmentRepository;
import com.se.spring_data_jpa.repository.EmployeeRepository;
import com.se.spring_data_jpa.service.EmployeeService;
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
        EmployeeResponseDTO dto = modelMapper.map(employee, EmployeeResponseDTO.class);
        if (employee.getDepartment() != null) {
            dto.setDeptId(employee.getDepartment().getDeptId());
        }
        return dto;
    }

    @Override
    public List<EmployeeResponseDTO> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public Optional<EmployeeResponseDTO> findById(String id) {
        return employeeRepository.findById(id)
                .map(this::mapToDTO);
    }

    @Override
    public EmployeeResponseDTO save(EmployeeCreateRequestDTO employee) {
        Employee emp = modelMapper.map(employee, Employee.class);
        emp.setEmpId(String.format("E%03d", employeeRepository.count() + 1));
        if (employee.getDeptId() != null) {
            departmentRepository.findById(employee.getDeptId())
                    .ifPresent(emp::setDepartment);
        }
        Employee savedEmp = employeeRepository.save(emp);
        return mapToDTO(savedEmp);
    }

    @Override
    public EmployeeResponseDTO update(EmployeeUpdateRequestDTO employee) {
        Employee emp = employeeRepository.findById(employee.getEmpId())
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employee.getEmpId()));
        modelMapper.map(employee, emp);
        if (employee.getDeptId() != null) {
            departmentRepository.findById(employee.getDeptId())
                    .ifPresent(emp::setDepartment);
        } else {
            emp.setDepartment(null);
        }
        Employee updatedEmp = employeeRepository.save(emp);
        return mapToDTO(updatedEmp);
    }

    @Override
    public void deleteById(String id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<EmployeeResponseDTO> findByDeptId(String deptId) {
        return employeeRepository.findByDepartment_DeptId(deptId)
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
    public List<EmployeeResponseDTO> findByAgeBetween(int minAge, int maxAge) {
        return employeeRepository.findByAgeBetween(minAge, maxAge)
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

    @Override
    public List<EmployeeResponseDTO> findBySalaryBetween(Double minSalary, Double maxSalary) {
        return employeeRepository.findBySalaryBetween(minSalary, maxSalary)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }
}