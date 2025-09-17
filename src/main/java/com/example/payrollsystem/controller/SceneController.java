package com.example.payrollsystem.controller;

import java.io.File;
import java.io.IOException;
import java.net.URL;

import com.example.payrollsystem.path.FXMLFilePaths;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneController extends Application {
    private static Stage stage;
    private static URL url;


    public static URL getUrl() {
        return url;
    }

    public static URL setUrl(URL url) {
        SceneController.url = url;
        return url;
    }



    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("MotorPH Employee Self Service Portal");
        stage.centerOnScreen();
        stage.show();
    }

    public static void loginScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.LOGIN_VIEW_FXML).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("MotorPH Employee Self Service Portal");
        stage.centerOnScreen();
        stage.show();
    }

    public static void employeeProfileScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.PROFILE_VIEW_FXML).toURI().toURL());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setFullScreen(false);
        stage.setTitle("My Personal Information");
        stage.centerOnScreen();
        stage.show();
    }

    public static void employeeTimesheetScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.TIMESHEET_VIEW_FXML).toURI().toURL());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setFullScreen(false);
        stage.setTitle("My Timesheets");
        stage.centerOnScreen();
        stage.show();
    }

    public static void employeePayslipScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.PAYSLIP_VIEW_FXML).toURI().toURL());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setFullScreen(false);
        stage.setTitle("My Payslips");
        stage.centerOnScreen();
        stage.show();
    }

    public static void employeeScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.PROFILE_VIEW_FXML).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Employee Records");
        stage.centerOnScreen();
        stage.show();
    }


    public static void leavesScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.LEAVE_REQUEST_FXML).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Leaves View");
        stage.centerOnScreen();
        stage.show();
    }

    public static void submitLeaveScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.SUBMIT_VIEW_FXML).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Submit Leave View");
        stage.centerOnScreen();
        stage.show();
    }

    public static void hrEmployeesListScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.HR_EMPLOYEES_VIEW).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Employees View");
        stage.centerOnScreen();
        stage.show();
    }

    public static void hrTimesheetsScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.HR_TIMESHEETS_VIEW).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Whole Timesheets View");
        stage.centerOnScreen();
        stage.show();
    }

    public static void hrLeaveRequestScene(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.HR_LEAVE_REQUEST_HANDLING_VIEW).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Leave Request Handling View");
        stage.centerOnScreen();
        stage.show();
    }

    public static void payrollEmployeePayslip(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.PAYROLL_EMPLOYEE_PAYSLIPS).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Employee Payroll View");
        stage.centerOnScreen();
        stage.show();
    }

    public static void generateEmployeePayslip(ActionEvent event) throws IOException {
        setUrl(new File(FXMLFilePaths.PAYROLL_GENERATE_PAYSLIPS).toURI().toURL());
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Generate Multiple Payslips");
        stage.centerOnScreen();
        stage.show();
    }




    /**
     * HR CRUD
     */
    public static void createEmployeeRecord(ActionEvent actionEvent) throws IOException {
        setUrl(new File(FXMLFilePaths.HR_CREATE_EMPLOYEE_VIEW).toURI().toURL());
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getUrl())));
        stage.setTitle("Create Employee Record");
        stage.centerOnScreen();
        stage.show();
    }
}
