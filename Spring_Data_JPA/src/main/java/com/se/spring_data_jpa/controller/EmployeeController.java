package com.se.spring_data_jpa.controller;

import com.se.spring_data_jpa.dto.request.EmployeeCreateRequestDTO;
import com.se.spring_data_jpa.dto.response.EmployeeResponseDTO;
import com.se.spring_data_jpa.service.EmployeeService;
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
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
        List<EmployeeResponseDTO> employees = employeeService.findAll();
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable String id) {
        return employeeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createEmployee(@RequestBody EmployeeCreateRequestDTO employee) {
        try {
            EmployeeResponseDTO createdEmployee = employeeService.save(employee);
            return ResponseEntity.ok(createdEmployee);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping
    public ResponseEntity<?> updateEmployee(@RequestBody EmployeeCreateRequestDTO employee) {
        try {
            EmployeeResponseDTO updatedEmployee = employeeService.save(employee);
            return ResponseEntity.ok(updatedEmployee);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String id) {
        employeeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/name")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesByName(@RequestParam String name) {
        List<EmployeeResponseDTO> employees = employeeService.findByEmpNameContainingIgnoreCase(name);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/department/{deptId}")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesByDeptId(@PathVariable String deptId) {
        List<EmployeeResponseDTO> employees = employeeService.findByDeptId(deptId);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/age")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesByAge(@RequestParam int age) {
        List<EmployeeResponseDTO> employees = employeeService.findByAge(age);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/age/{age}")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesByAgeBetween(@PathVariable int age) {
        List<EmployeeResponseDTO> employees = employeeService.findByAgeBetween(age - 5, age + 5);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/salary")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesBySalary(@RequestParam Double salary) {
        List<EmployeeResponseDTO> employees = employeeService.findBySalary(salary);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/salary/{salary}")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesBySalaryBetween(@PathVariable Double salary) {
        List<EmployeeResponseDTO> employees = employeeService.findBySalaryBetween(salary - 1000, salary + 1000);
        if(employees.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }
}