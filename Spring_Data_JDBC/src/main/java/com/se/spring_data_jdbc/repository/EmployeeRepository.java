package com.se.spring_data_jdbc.repository;

import com.se.spring_data_jdbc.model.Employee;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends CrudRepository<Employee, String> {
    List<Employee> findByDeptId(String deptId); // Tìm theo mối quan hệ
    List<Employee> findByEmpNameContainingIgnoreCase(String name);
    List<Employee> findByAge(int age);
    List<Employee> findByAgeBetween(int minAge, int maxAge);
    List<Employee> findBySalary(double salary);
    List<Employee> findBySalaryBetween(Double minSalary, Double maxSalary);
}
