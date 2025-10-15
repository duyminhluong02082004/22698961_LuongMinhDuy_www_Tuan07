package com.se.spring_data_mongodb.dto.request;

import lombok.Data;

@Data
public class EmployeeUpdateRequestDTO {
    private String empId;
    private String empName;
    private String deptId;
    private Double salary;
    private String email;
    private int age;
    private int status;
}