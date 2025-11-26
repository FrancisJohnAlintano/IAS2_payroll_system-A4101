package com.example.payrollsystem.controller;

import java.nio.file.Path;
import java.sql.*;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

//import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.CurrentUser;
//import com.example.payrollsystem.path.CSVFileNames;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.mindrot.jbcrypt.BCrypt;

public class LoginController {
    @FXML
    private PasswordField pwdField;

    @FXML
    private TextField usernameField;

    @FXML
    public int EmployeeID;


    public boolean verifyUser(String username, String pwd) throws SQLException {

        String DB_URL = "jdbc:sqlite:users.db";
        String sql = "SELECT EmployeeID, password FROM users WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
//                int empNum = rs.getInt("EmployeeID");
                EmployeeID = rs.getInt("EmployeeID");
                String dbPassword = rs.getString("password");

                if (BCrypt.checkpw(pwd, dbPassword)) {
//                    CurrentUser.setEmployeeNumber(empNum);
                    CurrentUser.setEmployeeNumber(EmployeeID);
                    return true;
                }

            }

        } catch (SQLException e) {
            System.err.println("[verifyUser] DB error: " + e.getMessage());
        }

        return false;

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

    public boolean hasPayrollAdministratorRole(int EmployeeID) {
        String url = "jdbc:sqlite:users.db";
        String sql = "SELECT role FROM roles WHERE EmployeeID = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, EmployeeID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return "Payroll Manager".equalsIgnoreCase(rs.getString("role"));
            }

        } catch (SQLException e) {
            System.err.println("[hasPayrollAdministratorRole] DB error: " + e.getMessage());
        }
        return false;
    }

    public boolean hasHRAdministratorRole(int EmployeeID) {
        String url = "jdbc:sqlite:users.db";
        String sql = "SELECT role FROM roles WHERE EmployeeID = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, EmployeeID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return "HR Manager".equalsIgnoreCase(rs.getString("role"));
            }

        } catch (SQLException e) {
            System.err.println("[hasHRAdministratorRole] DB error: " + e.getMessage());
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