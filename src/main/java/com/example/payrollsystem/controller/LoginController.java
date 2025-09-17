package com.example.payrollsystem.controller;

import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.CurrentUser;
import com.example.payrollsystem.path.CSVFileNames;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private PasswordField pwdField;

    @FXML
    private TextField usernameField;


    private boolean verifyUser(String username, String pwd) {
        try {
            AtomicBoolean found = new AtomicBoolean(false);
            CSVUtil.readAllLines(Path.of(CSVFileNames.USER_CREDENTIALS_CSV))
                    .stream()
                    .filter(user -> user[1].equals(username) && user[2].equals(pwd))
                    .findFirst()
                    .ifPresent(user -> {
                        CurrentUser.setEmployeeNumber(Integer.parseInt(user[0]));
                        found.set(true);
                    });
            return found.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    public void loginClicked(ActionEvent event) throws Exception {
        boolean isVerified = verifyUser(usernameField.getText(), pwdField.getText());


        if (isVerified) {
            if (hasHRAdministratorRole(CurrentUser.getEmployeeNumber())) {
                System.out.println("HR Admin Login Success");
                ButtonType buttonType = askYesNoCancel("Do you want to login as HR Administrator");

                if (buttonType.getButtonData().toString().equals("YES")) {
                    SceneController.hrEmployeesListScene(event);
                }
                else {
                    SceneController.employeeProfileScene(event);
                }
            }
            else if (hasPayrollAdministratorRole(CurrentUser.getEmployeeNumber())) {
                ButtonType buttonType = askYesNoCancel("Do you want to login as Payroll Administrator");

                if (buttonType.getButtonData().toString().equals("YES")) {
                    SceneController.payrollEmployeePayslip(event);
                }
                else {
                    SceneController.employeeProfileScene(event);
                }
            }
            else {
                System.out.println("Employee Login Success");
                SceneController.employeeProfileScene(event);
                System.out.println(CurrentUser.getEmployeeNumber());
            }
        } else {
            System.out.println("Login Failed");
            Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid username/password. Please try again.");
            alert.showAndWait();
            usernameField.requestFocus();
        }
    }

    private boolean hasPayrollAdministratorRole(int employeeNumber) throws Exception {
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.ROLE_BASED_ACCESS_CONTROL));
        list.remove(0); // remove header


        for (String[] rowData : list) {
            if (employeeNumber == Integer.parseInt(rowData[0]) && rowData[1].equals("Payroll Manager")) {
                return true;
            }
        }
        return false;
    }

    public boolean hasHRAdministratorRole(int employeeNumber) throws Exception {
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.ROLE_BASED_ACCESS_CONTROL));
        list.remove(0); // remove header

        for (String[] rowData : list) {
            if (employeeNumber == Integer.parseInt(rowData[0]) && rowData[1].equals("HR Manager")) {
                return true;
            }
        }
        return false;
    }

    private ButtonType askYesNoCancel(String question) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText(question);
        alert.getButtonTypes().setAll(ButtonType.YES,
                ButtonType.NO);
        return alert.showAndWait().get();
    }

    public void forgotPassword(ActionEvent event) {
        System.out.println("In development...");
    }
}