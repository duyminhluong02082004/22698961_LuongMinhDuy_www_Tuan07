package com.se.spring_data_jpa.model;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @Column(name = "emp_id")
    private String empId;
    @Column(name = "emp_name")
    private String empName;

    private String email;
    private int age;
    private int status;
    private Double salary;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;
}