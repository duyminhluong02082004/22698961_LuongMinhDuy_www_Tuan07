package com.se.spring_data_mongodb.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "employees")
public class Employee {
    @Id
    private String id;
    private String empId;
    private String empName;
    private String email;
    private int age;
    private int status;
    private String deptId;
    private Double salary;
}