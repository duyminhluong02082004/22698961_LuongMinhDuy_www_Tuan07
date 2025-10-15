package com.se.spring_data_jpa.repository;

import com.se.spring_data_jpa.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {
    List<Employee> findByDepartment_DeptId(String deptId);
    List<Employee> findByEmpNameContainingIgnoreCase(String name);
    List<Employee> findByAge(int age);
    List<Employee> findByAgeBetween(int minAge, int maxAge);
    List<Employee> findBySalary(Double salary);
    List<Employee> findBySalaryBetween(Double minSalary, Double maxSalary);
}
