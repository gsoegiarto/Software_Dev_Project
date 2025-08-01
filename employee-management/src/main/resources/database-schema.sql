-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS employeeData;
USE employeeData;

-- Create employees table
CREATE TABLE IF NOT EXISTS employees (
    empId INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    ssn VARCHAR(9),
    jobTitle VARCHAR(100),
    division VARCHAR(50),
    salary DECIMAL(10,2),
    hireDate DATE,
    INDEX idx_name (name),
    INDEX idx_ssn (ssn),
    INDEX idx_jobTitle (jobTitle),
    INDEX idx_division (division)
);

-- Create pay_history table for tracking pay statements
CREATE TABLE IF NOT EXISTS pay_history (
    payId INT PRIMARY KEY AUTO_INCREMENT,
    empId INT,
    payPeriod DATE,
    grossPay DECIMAL(10,2),
    deductions DECIMAL(10,2),
    netPay DECIMAL(10,2),
    FOREIGN KEY (empId) REFERENCES employees(empId) ON DELETE CASCADE,
    INDEX idx_empId (empId),
    INDEX idx_payPeriod (payPeriod)
);