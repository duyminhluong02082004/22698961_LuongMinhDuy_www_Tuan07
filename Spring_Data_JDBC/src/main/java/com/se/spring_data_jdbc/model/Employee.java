package com.se.spring_data_jdbc.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table("employees")
public class Employee {
    @Id
    @Column("emp_id")
    private String empId;
    @Column("emp_name")
    private String empName;
    private String email;
    private int age;
    private int status;
    @Column("dept_id")
    private String deptId;
    private Double salary;
}
