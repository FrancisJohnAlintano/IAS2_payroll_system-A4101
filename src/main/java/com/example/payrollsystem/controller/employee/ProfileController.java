package com.example.payrollsystem.controller.employee;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.model.CurrentUser;
import com.example.payrollsystem.repository.CSVEmployeeRepository;
import com.example.payrollsystem.repository.EmployeeRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ProfileController implements Initializable {

    @FXML
    private Button leaveRequestClicked;

    @FXML
    private Button payslipClicked;


    @FXML
    private Button profileClicked;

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
    private TextField tf_philhealthNumber;

    @FXML
    private TextField tf_phoneAllowance;

    @FXML
    private TextField tf_phoneNumber;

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
    private Button timesheetClicked;

    @FXML
    void modifyClicked(ActionEvent event) {
        tf_address.requestFocus();
    }

    @FXML
    void saveClicked(ActionEvent event) throws Exception {
        String[] newData = {
                tf_employeeNumber.getText(),
                tf_lastName.getText(),
                tf_firstName.getText(),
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
                tf_basicSalary.getText(),
                tf_riceSubsidy.getText(),
                tf_phoneAllowance.getText(),
                tf_clothingAllowance.getText(),
                tf_grossSemiMonthlyRate.getText(),
                tf_hourlyRate.getText()
        };

        new CSVEmployeeRepository().updateEmployee(CurrentUser.getEmployeeNumber(), newData);

        initialize(null,null);
        System.out.println("WOAHHHH");
    }

    @FXML
    void logoutClicked(ActionEvent event) throws IOException {
        SceneController.loginScene(event);
    }

    public void profileClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeeProfileScene(actionEvent);
    }

    public void timesheetClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeeTimesheetScene(actionEvent);
    }

    public void leaveRequestClicked(ActionEvent actionEvent) throws IOException {
        SceneController.leavesScene(actionEvent);
    }

    public void payslipClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeePayslipScene(actionEvent);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            String[] currentUserProfile = new CSVEmployeeRepository().getEmployeeRecordByID(CurrentUser.getEmployeeNumber());
            tf_employeeNumber.setText(currentUserProfile[0]);
            tf_lastName.setText(currentUserProfile[1]);
            tf_firstName.setText(currentUserProfile[2]);
            tf_birthday.setText(currentUserProfile[3]);
            tf_address.setText(currentUserProfile[4]);
            tf_phoneNumber.setText(currentUserProfile[5]);
            tf_sssNumber.setText(currentUserProfile[6]);
            tf_philhealthNumber.setText(currentUserProfile[7]);
            tf_tinNumber.setText(currentUserProfile[8]);
            tf_pagibigNumber.setText(currentUserProfile[9]);
            tf_status.setText(currentUserProfile[10]);
            tf_position.setText(currentUserProfile[11]);
            tf_immediateSupervisor.setText(currentUserProfile[12]);
            tf_basicSalary.setText(currentUserProfile[13]);
            tf_riceSubsidy.setText(currentUserProfile[14]);
            tf_phoneAllowance.setText(currentUserProfile[15]);
            tf_clothingAllowance.setText(currentUserProfile[16]);
            tf_grossSemiMonthlyRate.setText(currentUserProfile[17]);
            tf_hourlyRate.setText(currentUserProfile[18]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
