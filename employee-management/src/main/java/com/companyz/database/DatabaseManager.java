package com.companyz.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/employeeData";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
    
    public static void initializeDatabase() throws SQLException {
        try (Connection conn = getConnection()) {
            createEmployeeTable(conn);
            createPayHistoryTable(conn);
            ensureSSNColumn(conn);
        }
    }
    
    private static void createEmployeeTable(Connection conn) throws SQLException {
        String createEmployeeTable = """
            CREATE TABLE IF NOT EXISTS employees (
                empId INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100) NOT NULL,
                ssn VARCHAR(9),
                jobTitle VARCHAR(100),
                division VARCHAR(50),
                salary DECIMAL(10,2),
                hireDate DATE
            )
        """;
        
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createEmployeeTable);
        }
    }
    
    private static void createPayHistoryTable(Connection conn) throws SQLException {
        String createPayHistoryTable = """
            CREATE TABLE IF NOT EXISTS pay_history (
                payId INT PRIMARY KEY AUTO_INCREMENT,
                empId INT,
                payPeriod DATE,
                grossPay DECIMAL(10,2),
                deductions DECIMAL(10,2),
                netPay DECIMAL(10,2),
                FOREIGN KEY (empId) REFERENCES employees(empId) ON DELETE CASCADE
            )
        """;
        
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createPayHistoryTable);
        }
    }
    
    private static void ensureSSNColumn(Connection conn) throws SQLException {
        DatabaseMetaData metaData = conn.getMetaData();
        ResultSet columns = metaData.getColumns(null, null, "employees", "ssn");
        if (!columns.next()) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("ALTER TABLE employees ADD COLUMN ssn VARCHAR(9)");
            }
        }
    }
    
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void closeStatement(PreparedStatement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void closeResultSet(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}