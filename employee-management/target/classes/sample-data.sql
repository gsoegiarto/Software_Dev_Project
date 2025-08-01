USE employeeData;

-- Insert sample employees
INSERT INTO employees (name, ssn, jobTitle, division, salary, hireDate) VALUES
('John Smith', '123456789', 'Software Engineer', 'IT', 75000.00, '2022-01-15'),
('Sarah Johnson', '234567890', 'Senior Developer', 'IT', 85000.00, '2021-03-10'),
('Michael Brown', '345678901', 'Project Manager', 'IT', 95000.00, '2020-06-01'),
('Emily Davis', '456789012', 'Business Analyst', 'Finance', 68000.00, '2022-08-20'),
('David Wilson', '567890123', 'HR Manager', 'HR', 72000.00, '2021-11-05'),
('Lisa Anderson', '678901234', 'Marketing Specialist', 'Marketing', 58000.00, '2023-02-14'),
('Robert Taylor', '789012345', 'Senior Analyst', 'Finance', 78000.00, '2021-09-12'),
('Jennifer Martinez', '890123456', 'UI/UX Designer', 'IT', 70000.00, '2022-04-03'),
('Christopher Lee', '901234567', 'Sales Manager', 'Sales', 82000.00, '2020-12-18'),
('Amanda Garcia', '012345678', 'Accountant', 'Finance', 62000.00, '2023-01-07'),
('James Rodriguez', '123450987', 'Network Administrator', 'IT', 73000.00, '2022-07-25'),
('Michelle Thompson', '234561098', 'Content Writer', 'Marketing', 55000.00, '2023-03-11'),
('Daniel White', '345672109', 'Quality Assurance', 'IT', 66000.00, '2022-10-30'),
('Jessica Clark', '456783210', 'Training Coordinator', 'HR', 59000.00, '2023-05-08'),
('Ryan Lewis', '567894321', 'Database Administrator', 'IT', 79000.00, '2021-08-16');

-- Insert sample pay history data
INSERT INTO pay_history (empId, payPeriod, grossPay, deductions, netPay) VALUES
-- John Smith (empId: 1)
(1, '2024-01-31', 6250.00, 1875.00, 4375.00),
(1, '2024-02-29', 6250.00, 1875.00, 4375.00),
(1, '2024-03-31', 6250.00, 1875.00, 4375.00),
-- Sarah Johnson (empId: 2)
(2, '2024-01-31', 7083.33, 2125.00, 4958.33),
(2, '2024-02-29', 7083.33, 2125.00, 4958.33),
(2, '2024-03-31', 7083.33, 2125.00, 4958.33),
-- Michael Brown (empId: 3)
(3, '2024-01-31', 7916.67, 2375.00, 5541.67),
(3, '2024-02-29', 7916.67, 2375.00, 5541.67),
(3, '2024-03-31', 7916.67, 2375.00, 5541.67),
-- Emily Davis (empId: 4)
(4, '2024-01-31', 5666.67, 1700.00, 3966.67),
(4, '2024-02-29', 5666.67, 1700.00, 3966.67),
(4, '2024-03-31', 5666.67, 1700.00, 3966.67),
-- David Wilson (empId: 5)
(5, '2024-01-31', 6000.00, 1800.00, 4200.00),
(5, '2024-02-29', 6000.00, 1800.00, 4200.00),
(5, '2024-03-31', 6000.00, 1800.00, 4200.00);