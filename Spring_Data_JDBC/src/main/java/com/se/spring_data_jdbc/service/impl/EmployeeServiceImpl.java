package com.se.spring_data_jdbc.service.impl;

import com.se.spring_data_jdbc.dto.EmployeeCreateRequestDTO;
import com.se.spring_data_jdbc.dto.EmployeeUpdateRequestDTO;
import com.se.spring_data_jdbc.model.Employee;
import com.se.spring_data_jdbc.repository.EmployeeRepository;
import com.se.spring_data_jdbc.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jdbc.core.JdbcAggregateTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private JdbcAggregateTemplate template;

    @Override
    public List<Employee> findAll() {
        return (List<Employee>) employeeRepository.findAll();
    }

    @Override
    public Optional<Employee> findById(String id) {
        return employeeRepository.findById(id);
    }

    @Override
    public Employee save(EmployeeCreateRequestDTO employee) {
        Employee em = modelMapper.map(employee, Employee.class);
        em.setEmpId(String.format("E%03d", employeeRepository.count() + 1));
        return template.insert(em);
    }

    @Override
    public Employee update(EmployeeUpdateRequestDTO dto) {
        Employee e = employeeRepository.findById(dto.getEmpId())
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + dto.getEmpId()));
        modelMapper.map(dto, e);
        return employeeRepository.save(e);
    }

    @Override
    public void deleteById(String id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> findByDeptId(String deptId) {
        return employeeRepository.findByDeptId(deptId);
    }

    @Override
    public List<Employee> findByEmpNameContainingIgnoreCase(String name) {
        return employeeRepository.findByEmpNameContainingIgnoreCase(name);
    }

    @Override
    public List<Employee> findByAge(int age) {
        return employeeRepository.findByAge(age);
    }

    @Override
    public List<Employee> findByAgeBetween(int minAge, int maxAge) {
        return employeeRepository.findByAgeBetween(minAge, maxAge);
    }

    @Override
    public List<Employee> findBySalary(double salary) {
        return employeeRepository.findBySalary(salary);
    }

    @Override
    public List<Employee> findBySalaryBetween(Double minSalary, Double maxSalary) {
        return employeeRepository.findBySalaryBetween(minSalary, maxSalary);
    }
}