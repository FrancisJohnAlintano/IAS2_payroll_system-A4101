package com.example.payrollsystem.controller.hr;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.model.Allowance;
import com.example.payrollsystem.model.Employee;
import com.example.payrollsystem.repository.CSVEmployeeRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.text.ParseException;

public class CreateEmployeeRecordController {

    @FXML
    private TextField tf_address;

    @FXML
    private TextField tf_basicSalary;

    @FXML
    private TextField tf_birthday;

    @FXML
    private TextField tf_clothingAllowance;

    @FXML
    private TextField tf_employeeNumber;

    @FXML
    private TextField tf_firstName;

    @FXML
    private TextField tf_grossSemiMonthlyRate;

    @FXML
    private TextField tf_hourlyRate;

    @FXML
    private TextField tf_immediateSupervisor;

    @FXML
    private TextField tf_lastName;

    @FXML
    private TextField tf_pagibigNumber;

    @FXML
    private TextField tf_phoneNumber;

    @FXML
    private TextField tf_philhealthNumber;

    @FXML
    private TextField tf_phoneAllowance;

    @FXML
    private TextField tf_position;

    @FXML
    private TextField tf_riceSubsidy;

    @FXML
    private TextField tf_sssNumber;

    @FXML
    private TextField tf_status;

    @FXML
    private TextField tf_tinNumber;

    @FXML
    void saveEmployeeClicked(ActionEvent event) throws IOException {

        // Validate every textfields, every fields should not be null
        boolean isTextFieldNotEmpty = validateTextFields(
                tf_address,
                tf_basicSalary,
                tf_birthday,
                tf_clothingAllowance,
                tf_employeeNumber,
                tf_firstName,
                tf_grossSemiMonthlyRate,
                tf_hourlyRate,
                tf_immediateSupervisor,
                tf_lastName,
                tf_pagibigNumber,
                tf_phoneNumber,
                tf_philhealthNumber,
                tf_phoneAllowance,
                tf_position,
                tf_riceSubsidy,
                tf_sssNumber,
                tf_status,
                tf_tinNumber
        );


        if (isTextFieldNotEmpty) {
            Employee employee = new Employee(
                    Integer.valueOf(tf_employeeNumber.getText()),
                    tf_firstName.getText(),
                    tf_lastName.getText(),
                    tf_birthday.getText(),
                    tf_address.getText(),
                    tf_phoneNumber.getText(),
                    tf_sssNumber.getText(),
                    tf_philhealthNumber.getText(),
                    tf_tinNumber.getText(),
                    tf_pagibigNumber.getText(),
                    tf_status.getText(),
                    tf_position.getText(),
                    tf_immediateSupervisor.getText(),
                    Integer.parseInt(tf_basicSalary.getText()),
                    Integer.parseInt(tf_grossSemiMonthlyRate.getText()),
                    Float.valueOf(tf_hourlyRate.getText())
            );

            Allowance allowance = new Allowance(Integer.parseInt(tf_riceSubsidy.getText()), Integer.parseInt(tf_phoneAllowance.getText()), Integer.parseInt(tf_clothingAllowance.getText()));

            new CSVEmployeeRepository().createEmployee(employee, allowance);
            SceneController.hrEmployeesListScene(event);
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR,"Please provide input for the currently focused text field.");
            alert.showAndWait();
        }
    }

    public void cancelClicked(ActionEvent actionEvent) throws IOException {
        SceneController.hrEmployeesListScene(actionEvent);
    }

    private boolean validateTextFields(TextField... textFields) {
        for (TextField textField : textFields) {
            if (textField.getText() == null || textField.getText().trim().isEmpty()) {
                textField.requestFocus();
                return false;
            }
        }
        return true;
    }
}
