package com.se.spring_data_jdbc.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table("departments")
public class Department {
    @Id
    @Column("dept_id")
    private String deptId;
    @Column("dept_name")
    private String deptName;
    private List<Employee> employees;
}
