package com.se.spring_data_jpa.dto.response;

import lombok.Data;

@Data
public class EmployeeResponseDTO {
    private String empId;
    private String empName;
    private String email;
    private int age;
    private int status;
    private String deptId;
    private Double salary;
}
