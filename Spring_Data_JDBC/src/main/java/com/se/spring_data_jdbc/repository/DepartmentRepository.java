package com.se.spring_data_jdbc.repository;

import com.se.spring_data_jdbc.model.Department;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends CrudRepository<Department, String> {
}
