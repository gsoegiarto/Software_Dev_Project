package com.companyz.ui;

import java.time.LocalDate;

import com.companyz.model.Employee;

import javafx.geometry.Insets;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class EmployeeDialog extends Dialog<Employee> {
    private TextField nameField;
    private TextField ssnField;
    private TextField jobTitleField;
    private TextField divisionField;
    private TextField salaryField;
    private DatePicker hireDatePicker;
    
    public EmployeeDialog(String title, Employee employee) {
        setTitle(title);
        setHeaderText(employee == null ? "Enter new employee information:" : "Update employee information:");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        nameField = new TextField();
        ssnField = new TextField();
        jobTitleField = new TextField();
        divisionField = new TextField();
        salaryField = new TextField();
        hireDatePicker = new DatePicker();
        
        if (employee != null) {
            nameField.setText(employee.getName());
            ssnField.setText(employee.getSsn());
            jobTitleField.setText(employee.getJobTitle());
            divisionField.setText(employee.getDivision());
            salaryField.setText(String.valueOf(employee.getSalary()));
            if (!employee.getHireDate().isEmpty()) {
                hireDatePicker.setValue(LocalDate.parse(employee.getHireDate()));
            }
        }
        
        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("SSN (no dashes):"), 0, 1);
        grid.add(ssnField, 1, 1);
        grid.add(new Label("Job Title:"), 0, 2);
        grid.add(jobTitleField, 1, 2);
        grid.add(new Label("Division:"), 0, 3);
        grid.add(divisionField, 1, 3);
        grid.add(new Label("Salary:"), 0, 4);
        grid.add(salaryField, 1, 4);
        grid.add(new Label("Hire Date:"), 0, 5);
        grid.add(hireDatePicker, 1, 5);
        
        getDialogPane().setContent(grid);
        
        ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);
        
        setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                if (isValidInput()) {
                    try {
                        return new Employee(
                            employee != null ? employee.getEmpId() : 0,
                            nameField.getText().trim(),
                            ssnField.getText().trim(),
                            jobTitleField.getText().trim(),
                            divisionField.getText().trim(),
                            Double.parseDouble(salaryField.getText().trim()),
                            hireDatePicker.getValue() != null ? hireDatePicker.getValue().toString() : ""
                        );
                    } catch (NumberFormatException e) {
                        return null;
                    }
                }
            }
            return null;
        });
    }
    
    private boolean isValidInput() {
        if (nameField.getText().trim().isEmpty()) {
            return false;
        }
        
        String ssn = ssnField.getText().trim();
        if (!ssn.isEmpty() && (ssn.length() != 9 || !ssn.matches("\\d{9}"))) {
            return false;
        }
        
        try {
            double salary = Double.parseDouble(salaryField.getText().trim());
            if (salary < 0) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        
        return true;
    }
}