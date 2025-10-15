package com.se.spring_data_jdbc.controller;

import com.se.spring_data_jdbc.dto.EmployeeCreateRequestDTO;
import com.se.spring_data_jdbc.dto.EmployeeUpdateRequestDTO;
import com.se.spring_data_jdbc.model.Employee;
import com.se.spring_data_jdbc.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.findAll();
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable String id) {
        return employeeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/department/{deptId}")
    public ResponseEntity<List<Employee>> getEmployeesByDeptId(@PathVariable String deptId) {
        List<Employee> employees = employeeService.findByDeptId(deptId);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @PostMapping
    public ResponseEntity<?> createEmployee(@RequestBody EmployeeCreateRequestDTO employee) {
        try {
            Employee createdEmployee = employeeService.save(employee);
            return ResponseEntity.ok(createdEmployee);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping
    public ResponseEntity<?> updateEmployee(@RequestBody EmployeeUpdateRequestDTO employee) {
        try {
            Employee updatedEmployee = employeeService.update(employee);
            return ResponseEntity.ok(updatedEmployee);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {
        employeeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/name")
    public ResponseEntity<List<Employee>> getEmployeesByName(@RequestParam String name) {
        List<Employee> employees = employeeService.findByEmpNameContainingIgnoreCase(name);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/age/{age}")
    public ResponseEntity<List<Employee>> getEmployeesByAge(@PathVariable int age) {
        List<Employee> employees = employeeService.findByAge(age);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/age")
    public ResponseEntity<List<Employee>> getEmployeesByAgeBetween(@RequestParam int minAge, @RequestParam int maxAge) {
        List<Employee> employees = employeeService.findByAgeBetween(minAge, maxAge);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/salary/{salary}")
    public ResponseEntity<List<Employee>> getEmployeesBySalary(@PathVariable double salary) {
        List<Employee> employees = employeeService.findBySalary(salary);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/salary")
    public ResponseEntity<List<Employee>> getEmployeesBySalaryBetween(@RequestParam Double minSalary, @RequestParam Double maxSalary) {
        List<Employee> employees = employeeService.findBySalaryBetween(minSalary, maxSalary);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }
}