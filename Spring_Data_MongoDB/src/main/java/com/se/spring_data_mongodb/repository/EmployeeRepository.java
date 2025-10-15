package com.se.spring_data_mongodb.repository;
import com.se.spring_data_mongodb.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {
    List<Employee> findByDeptId(String deptId);
    List<Employee> findByEmpNameContainingIgnoreCase(String name);
    List<Employee> findByAge(int age);
    List<Employee> findBySalary(Double salary);

    Optional<Employee> findByEmpId(String id);
}
