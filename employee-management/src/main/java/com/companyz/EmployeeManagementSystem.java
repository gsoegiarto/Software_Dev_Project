package com.companyz;

import com.companyz.database.DatabaseManager;
import com.companyz.model.Employee;
import com.companyz.ui.EmployeeDialog;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EmployeeManagementSystem extends Application {
    
    private TableView<Employee> employeeTable;
    private ObservableList<Employee> employeeData;
    private TextField searchField;
    private ComboBox<String> searchType;
    private TextArea reportArea;
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Employee Management System - Company Z");
        
        try {
            DatabaseManager.initializeDatabase();
        } catch (SQLException e) {
            showAlert("Database Error", "Failed to initialize database: " + e.getMessage());
            return;
        }
        
        BorderPane root = new BorderPane();
        
        root.setTop(createSearchSection());
        root.setCenter(createTableSection());
        root.setRight(createControlSection());
        
        loadEmployeeData();
        
        Scene scene = new Scene(root, 1200, 700);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private VBox createSearchSection() {
        VBox searchBox = new VBox(10);
        searchBox.setPadding(new Insets(10));
        searchBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label searchLabel = new Label("Search Employees:");
        searchLabel.setStyle("-fx-font-weight: bold;");
        
        HBox searchControls = new HBox(10);
        searchControls.setAlignment(Pos.CENTER_LEFT);
        
        searchType = new ComboBox<>();
        searchType.getItems().addAll("Name", "SSN", "Employee ID");
        searchType.setValue("Name");
        
        searchField = new TextField();
        searchField.setPromptText("Enter search term...");
        searchField.setPrefWidth(200);
        
        Button searchBtn = new Button("Search");
        searchBtn.setOnAction(e -> searchEmployees());
        
        Button clearBtn = new Button("Clear");
        clearBtn.setOnAction(e -> {
            searchField.clear();
            loadEmployeeData();
        });
        
        searchControls.getChildren().addAll(
            new Label("Search by:"), searchType, searchField, searchBtn, clearBtn
        );
        
        searchBox.getChildren().addAll(searchLabel, searchControls);
        return searchBox;
    }
    
    private VBox createTableSection() {
        VBox tableBox = new VBox(10);
        tableBox.setPadding(new Insets(10));
        
        Label tableLabel = new Label("Employee Data:");
        tableLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        employeeTable = new TableView<>();
        employeeData = FXCollections.observableArrayList();
        
        TableColumn<Employee, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("empId"));
        idCol.setPrefWidth(50);
        
        TableColumn<Employee, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(150);
        
        TableColumn<Employee, String> ssnCol = new TableColumn<>("SSN");
        ssnCol.setCellValueFactory(new PropertyValueFactory<>("ssn"));
        ssnCol.setPrefWidth(100);
        
        TableColumn<Employee, String> jobTitleCol = new TableColumn<>("Job Title");
        jobTitleCol.setCellValueFactory(new PropertyValueFactory<>("jobTitle"));
        jobTitleCol.setPrefWidth(120);
        
        TableColumn<Employee, String> divisionCol = new TableColumn<>("Division");
        divisionCol.setCellValueFactory(new PropertyValueFactory<>("division"));
        divisionCol.setPrefWidth(100);
        
        TableColumn<Employee, Double> salaryCol = new TableColumn<>("Salary");
        salaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));
        salaryCol.setPrefWidth(100);
        
        TableColumn<Employee, String> hireDateCol = new TableColumn<>("Hire Date");
        hireDateCol.setCellValueFactory(new PropertyValueFactory<>("hireDate"));
        hireDateCol.setPrefWidth(100);
        
        employeeTable.getColumns().addAll(idCol, nameCol, ssnCol, jobTitleCol, divisionCol, salaryCol, hireDateCol);
        employeeTable.setItems(employeeData);
        employeeTable.setPrefHeight(400);
        
        tableBox.getChildren().addAll(tableLabel, employeeTable);
        return tableBox;
    }
    
    private VBox createControlSection() {
        VBox controlBox = new VBox(10);
        controlBox.setPadding(new Insets(10));
        controlBox.setPrefWidth(300);
        
        Label mgmtLabel = new Label("Employee Management:");
        mgmtLabel.setStyle("-fx-font-weight: bold;");
        
        Button addBtn = new Button("Add Employee");
        addBtn.setPrefWidth(200);
        addBtn.setOnAction(e -> showAddEmployeeDialog());
        
        Button updateBtn = new Button("Update Selected");
        updateBtn.setPrefWidth(200);
        updateBtn.setOnAction(e -> showUpdateEmployeeDialog());
        
        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setPrefWidth(200);
        deleteBtn.setOnAction(e -> deleteSelectedEmployee());
        
        Button salaryUpdateBtn = new Button("Bulk Salary Update");
        salaryUpdateBtn.setPrefWidth(200);
        salaryUpdateBtn.setOnAction(e -> showSalaryUpdateDialog());
        
        Label reportsLabel = new Label("Reports:");
        reportsLabel.setStyle("-fx-font-weight: bold;");
        
        Button payHistoryBtn = new Button("Employee Pay History");
        payHistoryBtn.setPrefWidth(200);
        payHistoryBtn.setOnAction(e -> generatePayHistoryReport());
        
        Button payByTitleBtn = new Button("Pay by Job Title");
        payByTitleBtn.setPrefWidth(200);
        payByTitleBtn.setOnAction(e -> generatePayByTitleReport());
        
        Button payByDivisionBtn = new Button("Pay by Division");
        payByDivisionBtn.setPrefWidth(200);
        payByDivisionBtn.setOnAction(e -> generatePayByDivisionReport());
        
        Label reportLabel = new Label("Report Output:");
        reportLabel.setStyle("-fx-font-weight: bold;");
        
        reportArea = new TextArea();
        reportArea.setPrefHeight(200);
        reportArea.setEditable(false);
        reportArea.setWrapText(true);
        
        controlBox.getChildren().addAll(
            mgmtLabel, addBtn, updateBtn, deleteBtn, salaryUpdateBtn,
            new Separator(),
            reportsLabel, payHistoryBtn, payByTitleBtn, payByDivisionBtn,
            new Separator(),
            reportLabel, reportArea
        );
        
        return controlBox;
    }
    
    private void loadEmployeeData() {
        employeeData.clear();
        
        try (Connection conn = DatabaseManager.getConnection()) {
            String query = "SELECT * FROM employees ORDER BY empId";
            try (PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {
                
                while (rs.next()) {
                    Employee emp = new Employee(
                        rs.getInt("empId"),
                        rs.getString("name"),
                        rs.getString("ssn"),
                        rs.getString("jobTitle"),
                        rs.getString("division"),
                        rs.getDouble("salary"),
                        rs.getDate("hireDate") != null ? rs.getDate("hireDate").toString() : ""
                    );
                    employeeData.add(emp);
                }
            }
        } catch (SQLException e) {
            showAlert("Database Error", "Failed to load employee data: " + e.getMessage());
        }
    }
    
    private void searchEmployees() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadEmployeeData();
            return;
        }
        
        employeeData.clear();
        String searchColumn = switch (searchType.getValue()) {
            case "Name" -> "name";
            case "SSN" -> "ssn";
            case "Employee ID" -> "empId";
            default -> "name";
        };
        
        try (Connection conn = DatabaseManager.getConnection()) {
            String query = "SELECT * FROM employees WHERE " + searchColumn + " LIKE ? ORDER BY empId";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                if (searchColumn.equals("empId")) {
                    try {
                        int empId = Integer.parseInt(searchTerm);
                        String exactQuery = "SELECT * FROM employees WHERE empId = ? ORDER BY empId";
                        try (PreparedStatement exactStmt = conn.prepareStatement(exactQuery)) {
                            exactStmt.setInt(1, empId);
                            try (ResultSet rs = exactStmt.executeQuery()) {
                                while (rs.next()) {
                                    Employee emp = new Employee(
                                        rs.getInt("empId"),
                                        rs.getString("name"),
                                        rs.getString("ssn"),
                                        rs.getString("jobTitle"),
                                        rs.getString("division"),
                                        rs.getDouble("salary"),
                                        rs.getDate("hireDate") != null ? rs.getDate("hireDate").toString() : ""
                                    );
                                    employeeData.add(emp);
                                }
                            }
                        }
                        return;
                    } catch (NumberFormatException e) {
                        showAlert("Invalid Input", "Employee ID must be a number");
                        return;
                    }
                } else {
                    stmt.setString(1, "%" + searchTerm + "%");
                }
                
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Employee emp = new Employee(
                            rs.getInt("empId"),
                            rs.getString("name"),
                            rs.getString("ssn"),
                            rs.getString("jobTitle"),
                            rs.getString("division"),
                            rs.getDouble("salary"),
                            rs.getDate("hireDate") != null ? rs.getDate("hireDate").toString() : ""
                        );
                        employeeData.add(emp);
                    }
                }
            }
        } catch (SQLException e) {
            showAlert("Database Error", "Failed to search employees: " + e.getMessage());
        }
    }
    
    private void showAddEmployeeDialog() {
        EmployeeDialog dialog = new EmployeeDialog("Add Employee", null);
        Optional<Employee> result = dialog.showAndWait();
        
        result.ifPresent(employee -> {
            try (Connection conn = DatabaseManager.getConnection()) {
                String query = "INSERT INTO employees (name, ssn, jobTitle, division, salary, hireDate) VALUES (?, ?, ?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setString(1, employee.getName());
                    stmt.setString(2, employee.getSsn());
                    stmt.setString(3, employee.getJobTitle());
                    stmt.setString(4, employee.getDivision());
                    stmt.setDouble(5, employee.getSalary());
                    stmt.setDate(6, employee.getHireDate().isEmpty() ? null : Date.valueOf(employee.getHireDate()));
                    
                    stmt.executeUpdate();
                    loadEmployeeData();
                    showAlert("Success", "Employee added successfully");
                }
            } catch (SQLException e) {
                showAlert("Database Error", "Failed to add employee: " + e.getMessage());
            }
        });
    }
    
    private void showUpdateEmployeeDialog() {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No Selection", "Please select an employee to update");
            return;
        }
        
        EmployeeDialog dialog = new EmployeeDialog("Update Employee", selected);
        Optional<Employee> result = dialog.showAndWait();
        
        result.ifPresent(employee -> {
            try (Connection conn = DatabaseManager.getConnection()) {
                String query = "UPDATE employees SET name=?, ssn=?, jobTitle=?, division=?, salary=?, hireDate=? WHERE empId=?";
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setString(1, employee.getName());
                    stmt.setString(2, employee.getSsn());
                    stmt.setString(3, employee.getJobTitle());
                    stmt.setString(4, employee.getDivision());
                    stmt.setDouble(5, employee.getSalary());
                    stmt.setDate(6, employee.getHireDate().isEmpty() ? null : Date.valueOf(employee.getHireDate()));
                    stmt.setInt(7, selected.getEmpId());
                    
                    stmt.executeUpdate();
                    loadEmployeeData();
                    showAlert("Success", "Employee updated successfully");
                }
            } catch (SQLException e) {
                showAlert("Database Error", "Failed to update employee: " + e.getMessage());
            }
        });
    }
    
    private void deleteSelectedEmployee() {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No Selection", "Please select an employee to delete");
            return;
        }
        
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirm Delete");
        confirmation.setHeaderText("Delete Employee");
        confirmation.setContentText("Are you sure you want to delete " + selected.getName() + "?");
        
        Optional<ButtonType> result = confirmation.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try (Connection conn = DatabaseManager.getConnection()) {
                String query = "DELETE FROM employees WHERE empId = ?";
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, selected.getEmpId());
                    stmt.executeUpdate();
                    loadEmployeeData();
                    showAlert("Success", "Employee deleted successfully");
                }
            } catch (SQLException e) {
                showAlert("Database Error", "Failed to delete employee: " + e.getMessage());
            }
        }
    }
    
    private void showSalaryUpdateDialog() {
        Dialog<SalaryUpdate> dialog = new Dialog<>();
        dialog.setTitle("Bulk Salary Update");
        dialog.setHeaderText("Update salaries for employees within a salary range");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        TextField minSalaryField = new TextField();
        minSalaryField.setPromptText("58000");
        TextField maxSalaryField = new TextField();
        maxSalaryField.setPromptText("105000");
        TextField percentageField = new TextField();
        percentageField.setPromptText("3.2");
        
        grid.add(new Label("Minimum Salary:"), 0, 0);
        grid.add(minSalaryField, 1, 0);
        grid.add(new Label("Maximum Salary:"), 0, 1);
        grid.add(maxSalaryField, 1, 1);
        grid.add(new Label("Increase %:"), 0, 2);
        grid.add(percentageField, 1, 2);
        
        dialog.getDialogPane().setContent(grid);
        
        ButtonType updateButtonType = new ButtonType("Update", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(updateButtonType, ButtonType.CANCEL);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == updateButtonType) {
                try {
                    double minSalary = Double.parseDouble(minSalaryField.getText());
                    double maxSalary = Double.parseDouble(maxSalaryField.getText());
                    double percentage = Double.parseDouble(percentageField.getText());
                    return new SalaryUpdate(minSalary, maxSalary, percentage);
                } catch (NumberFormatException e) {
                    showAlert("Invalid Input", "Please enter valid numbers");
                    return null;
                }
            }
            return null;
        });
        
        Optional<SalaryUpdate> result = dialog.showAndWait();
        result.ifPresent(this::applySalaryUpdate);
    }
    
    private void applySalaryUpdate(SalaryUpdate update) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String query = "UPDATE employees SET salary = salary * (1 + ? / 100) WHERE salary >= ? AND salary < ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setDouble(1, update.percentage);
                stmt.setDouble(2, update.minSalary);
                stmt.setDouble(3, update.maxSalary);
                
                int updated = stmt.executeUpdate();
                loadEmployeeData();
                showAlert("Success", updated + " employee salaries updated successfully");
            }
        } catch (SQLException e) {
            showAlert("Database Error", "Failed to update salaries: " + e.getMessage());
        }
    }
    
    private void generatePayHistoryReport() {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No Selection", "Please select an employee to view pay history");
            return;
        }
        
        StringBuilder report = new StringBuilder();
        report.append("PAY HISTORY REPORT\n");
        report.append("==================\n");
        report.append("Employee: ").append(selected.getName()).append("\n");
        report.append("ID: ").append(selected.getEmpId()).append("\n");
        report.append("Job Title: ").append(selected.getJobTitle()).append("\n");
        report.append("Division: ").append(selected.getDivision()).append("\n");
        report.append("Current Salary: $").append(String.format("%.2f", selected.getSalary())).append("\n\n");
        
        try (Connection conn = DatabaseManager.getConnection()) {
            String query = "SELECT * FROM pay_history WHERE empId = ? ORDER BY payPeriod DESC";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, selected.getEmpId());
                try (ResultSet rs = stmt.executeQuery()) {
                    if (!rs.next()) {
                        report.append("No pay history records found.\n");
                        report.append("Note: This is a demo system. Pay history records would be\n");
                        report.append("populated by payroll processing in a production system.\n");
                    } else {
                        report.append("Pay Period    Gross Pay    Deductions    Net Pay\n");
                        report.append("------------------------------------------------\n");
                        do {
                            report.append(String.format("%-12s  $%8.2f    $%8.2f    $%8.2f\n",
                                rs.getDate("payPeriod"),
                                rs.getDouble("grossPay"),
                                rs.getDouble("deductions"),
                                rs.getDouble("netPay")));
                        } while (rs.next());
                    }
                }
            }
        } catch (SQLException e) {
            report.append("Error generating report: ").append(e.getMessage());
        }
        
        reportArea.setText(report.toString());
    }
    
    private void generatePayByTitleReport() {
        StringBuilder report = new StringBuilder();
        report.append("TOTAL PAY BY JOB TITLE REPORT\n");
        report.append("=============================\n");
        report.append("Current Month: ").append(LocalDate.now().getMonth()).append(" ").append(LocalDate.now().getYear()).append("\n\n");
        
        try (Connection conn = DatabaseManager.getConnection()) {
            String query = "SELECT jobTitle, COUNT(*) as employeeCount, SUM(salary) as totalSalary, AVG(salary) as avgSalary FROM employees WHERE jobTitle IS NOT NULL GROUP BY jobTitle ORDER BY totalSalary DESC";
            try (PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {
                
                report.append("Job Title                Count    Total Salary    Avg Salary\n");
                report.append("----------------------------------------------------------\n");
                
                double grandTotal = 0;
                while (rs.next()) {
                    String jobTitle = rs.getString("jobTitle");
                    int count = rs.getInt("employeeCount");
                    double total = rs.getDouble("totalSalary");
                    double avg = rs.getDouble("avgSalary");
                    grandTotal += total;
                    
                    report.append(String.format("%-20s %5d    $%10.2f    $%8.2f\n",
                        jobTitle, count, total, avg));
                }
                
                report.append("----------------------------------------------------------\n");
                report.append(String.format("GRAND TOTAL:                     $%10.2f\n", grandTotal));
            }
        } catch (SQLException e) {
            report.append("Error generating report: ").append(e.getMessage());
        }
        
        reportArea.setText(report.toString());
    }
    
    private void generatePayByDivisionReport() {
        StringBuilder report = new StringBuilder();
        report.append("TOTAL PAY BY DIVISION REPORT\n");
        report.append("============================\n");
        report.append("Current Month: ").append(LocalDate.now().getMonth()).append(" ").append(LocalDate.now().getYear()).append("\n\n");
        
        try (Connection conn = DatabaseManager.getConnection()) {
            String query = "SELECT division, COUNT(*) as employeeCount, SUM(salary) as totalSalary, AVG(salary) as avgSalary FROM employees WHERE division IS NOT NULL GROUP BY division ORDER BY totalSalary DESC";
            try (PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {
                
                report.append("Division                 Count    Total Salary    Avg Salary\n");
                report.append("----------------------------------------------------------\n");
                
                double grandTotal = 0;
                while (rs.next()) {
                    String division = rs.getString("division");
                    int count = rs.getInt("employeeCount");
                    double total = rs.getDouble("totalSalary");
                    double avg = rs.getDouble("avgSalary");
                    grandTotal += total;
                    
                    report.append(String.format("%-20s %5d    $%10.2f    $%8.2f\n",
                        division, count, total, avg));
                }
                
                report.append("----------------------------------------------------------\n");
                report.append(String.format("GRAND TOTAL:                     $%10.2f\n", grandTotal));
            }
        } catch (SQLException e) {
            report.append("Error generating report: ").append(e.getMessage());
        }
        
        reportArea.setText(report.toString());
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
    
    private static class SalaryUpdate {
        final double minSalary;
        final double maxSalary;
        final double percentage;
        
        SalaryUpdate(double minSalary, double maxSalary, double percentage) {
            this.minSalary = minSalary;
            this.maxSalary = maxSalary;
            this.percentage = percentage;
        }
    }
}