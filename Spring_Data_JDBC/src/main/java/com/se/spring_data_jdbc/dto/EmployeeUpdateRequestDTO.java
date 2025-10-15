package com.se.spring_data_jdbc.dto;

import lombok.Data;

@Data
public class EmployeeUpdateRequestDTO {
    private String empId;
    private String empName;
    private String deptId;
    private double salary;
    private String email;
    private int age;
    private int status;
}
