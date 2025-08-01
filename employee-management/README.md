# Employee Management System - Company Z

A JavaFX-based employee management system with MySQL database integration designed for Company Z's basic employee management needs.

## Features

### Core Functionality
- **Employee Management**: Add, update, delete, and search employees
- **Search Capabilities**: Search by name, SSN, or employee ID
- **Bulk Salary Updates**: Update salaries by percentage for specific salary ranges
- **Comprehensive Reports**: Pay history, pay by job title, and pay by division

### Database Features
- **MySQL Integration**: Full database connectivity with proper schema
- **SSN Column Support**: Automatic migration to add SSN column if needed
- **Pay History Tracking**: Separate table for tracking employee pay statements

## Requirements

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher
- JavaFX 17 or higher (included in dependencies)

## Setup Instructions

### 1. Database Setup

1. **Install MySQL** and ensure it's running on localhost:3306
2. **Create Database User**: 
   - Username: `root`
   - Password: `password`
   - Or modify `DatabaseManager.java` with your credentials

3. **Initialize Database**:
   ```sql
   source src/main/resources/database-schema.sql
   ```

4. **Load Sample Data** (optional):
   ```sql
   source src/main/resources/sample-data.sql
   ```

### 2. Application Setup

1. **Clone/Download** the project
2. **Navigate** to project directory
3. **Build** the project:
   ```bash
   mvn clean compile
   ```

4. **Run** the application:
   ```bash
   mvn javafx:run
   ```

## Usage Guide

### Main Interface
- **Search Section**: Top panel for searching employees
- **Employee Table**: Center panel displaying all employee data
- **Control Panel**: Right panel with management and reporting functions

### Employee Management
1. **Add Employee**: Click "Add Employee" button and fill in the form
2. **Update Employee**: Select an employee and click "Update Selected"
3. **Delete Employee**: Select an employee and click "Delete Selected"
4. **Search**: Use the search dropdown and text field to find specific employees

### Salary Updates
1. Click "Bulk Salary Update"
2. Enter minimum salary, maximum salary, and percentage increase
3. Example: 3.2% increase for salaries ≥$58,000 and <$105,000

### Reports
1. **Pay History**: Select an employee and click "Employee Pay History"
2. **Pay by Job Title**: Click "Pay by Job Title" for monthly totals
3. **Pay by Division**: Click "Pay by Division" for departmental totals

## Database Schema

### employees table
- `empId`: Primary key (auto-increment)
- `name`: Employee name (required)
- `ssn`: Social Security Number (9 digits, no dashes)
- `jobTitle`: Employee job title
- `division`: Department/division
- `salary`: Annual salary
- `hireDate`: Date of hire

### pay_history table
- `payId`: Primary key (auto-increment)
- `empId`: Foreign key to employees
- `payPeriod`: Pay period date
- `grossPay`: Gross pay amount
- `deductions`: Total deductions
- `netPay`: Net pay amount

## Project Structure

```
src/
├── main/
│   ├── java/com/companyz/
│   │   ├── EmployeeManagementSystem.java  # Main application class
│   │   ├── model/
│   │   │   └── Employee.java              # Employee data model
│   │   ├── database/
│   │   │   └── DatabaseManager.java       # Database utilities
│   │   └── ui/
│   │       └── EmployeeDialog.java        # Employee form dialog
│   └── resources/
│       ├── database-schema.sql            # Database creation script
│       └── sample-data.sql               # Sample data for testing
└── test/
    └── java/com/companyz/
        └── AppTest.java
```

## Configuration

### Database Connection
To change database connection settings, modify `DatabaseManager.java`:
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/employeeData";
private static final String DB_USER = "your_username";
private static final String DB_PASSWORD = "your_password";
```

## Troubleshooting

### Common Issues

1. **Database Connection Failed**
   - Ensure MySQL is running
   - Check username/password in `DatabaseManager.java`
   - Verify database exists: `CREATE DATABASE IF NOT EXISTS employeeData;`

2. **JavaFX Module Issues**
   - Ensure Java 17+ is installed
   - Use `mvn javafx:run` instead of `java -jar`

3. **Sample Data Not Loading**
   - Run `database-schema.sql` first
   - Then run `sample-data.sql`
   - Check for foreign key constraints

### System Requirements Met

✅ **Employee table with SSN column** (no dashes)  
✅ **Search functionality** (name, SSN, empId)  
✅ **Update employee data**  
✅ **Salary updates by percentage for salary ranges**  
✅ **Full-time employee pay history reports**  
✅ **Total pay by job title reports**  
✅ **Total pay by division reports**  
✅ **No user authentication required**

## License

This project is created for Company Z's internal use as a minimal working employee management system.