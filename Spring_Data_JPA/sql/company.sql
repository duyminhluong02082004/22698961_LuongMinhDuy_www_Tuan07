CREATE DATABASE IF NOT EXISTS company
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE company;

-- Tạo bảng Departments
CREATE TABLE IF NOT EXISTS departments (
    dept_id VARCHAR(50) PRIMARY KEY,
    dept_name VARCHAR(255) NOT NULL
);

-- Tạo bảng Employees
CREATE TABLE IF NOT EXISTS employees (
    emp_id VARCHAR(50) PRIMARY KEY,
    emp_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE,
    age INT,
    status INT,
    dept_id VARCHAR(50),
    salary DOUBLE,
    CONSTRAINT fk_department FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

-- Thêm dữ liệu Departments
INSERT INTO departments (dept_id, dept_name) VALUES ('D001', 'IT');company
INSERT INTO departments (dept_id, dept_name) VALUES ('D002', 'HR');
INSERT INTO departments (dept_id, dept_name) VALUES ('D003', 'Develop');

-- Thêm dữ liệu Employees
INSERT INTO employees (emp_id, emp_name, email, age, status, dept_id, salary)
VALUES 
('E001', 'Alice Packer', 'Alicepaker@gmail.com', 20, 1, 'D002', 1000),
('E002', 'Bob', 'bob@example.com', 30, 1, 'D001', 1200),
('E003', 'Charlie', 'charlie@example.com', 28, 0, 'D001', 1400),
('E004', 'Nguyen Van Dat', 'nguyenvandat@gmail.com', 25, 1, 'D001', 1600),
('E005', 'Peter Packer', 'Peter@gmail.com', 26, 0, 'D002', 1800),
('E006', 'Tom Cruise', 'Tom@gmail.com', 50, 0, 'D002', 2000),
('E007', 'Mai Lan Phuong', 'mlphuong@gmail.com', 22, 1, 'D002', 3000),
('E008', 'Pham Hoang Phong', 'phong@gmail.com', 22, 0, 'D002', 3000);
