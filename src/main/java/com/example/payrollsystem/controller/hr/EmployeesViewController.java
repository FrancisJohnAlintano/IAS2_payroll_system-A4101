package com.example.payrollsystem.controller.hr;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.Allowance;
import com.example.payrollsystem.model.Employee;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.repository.CSVEmployeeRepository;
import com.example.payrollsystem.util.DateUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lombok.SneakyThrows;

import java.io.Console;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class EmployeesViewController implements Initializable {

    @FXML
    private TableView<Employee> employeeTableView;

    @FXML
    private TableColumn<String, Employee> tc_address;

    @FXML
    private TableColumn<Integer, Employee> tc_basicSalary;

    @FXML
    private TableColumn<String, Employee> tc_birthday;

    @FXML
    private TableColumn<Integer, Employee> tc_employeeNumber;

    @FXML
    private TableColumn<String, Employee> tc_firstName;

    @FXML
    private TableColumn<Integer, Employee> tc_grossSemiMonthlyRate;

    @FXML
    private TableColumn<Float, Employee> tc_hourlyRate;

    @FXML
    private TableColumn<String, Employee> tc_immediateSupervisor;

    @FXML
    private TableColumn<String, Employee> tc_lastName;

    @FXML
    private TableColumn<String, Employee> tc_pagibigNumber;

    @FXML
    private TableColumn<String, Employee> tc_philhealthNumber;

    @FXML
    private TableColumn<String, Employee> tc_phoneNumber;

    @FXML
    private TableColumn<String, Employee> tc_position;

    @FXML
    private TableColumn<String, Employee> tc_sssNumber;

    @FXML
    private TableColumn<String, Employee> tc_status;

    @FXML
    private TableColumn<String, Employee> tc_tinNumber;


    public void addNewEmployeeClicked(ActionEvent actionEvent) throws IOException {
        SceneController.createEmployeeRecord(actionEvent);
    }

    public void displayAddNewEmployeeForm() {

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

    public void modifyEmployeeRecordClicked(ActionEvent actionEvent) throws Exception {
        if (employeeTableView.getSelectionModel().getSelectedItem() == null) {
           Alert alert = new Alert(Alert.AlertType.ERROR, "Before selecting \"modify employee,\" please choose\n the employee record.");
           alert.showAndWait();
        }
        else {
            String[] employee = new CSVEmployeeRepository().getEmployeeRecordByID(employeeTableView.getSelectionModel().getSelectedItem().getEmployeeNumber());

            // Create Labels for each attribute
            Label firstNameLabel = new Label("First Name:");
            Label lastNameLabel = new Label("Last Name:");
            Label birthdayLabel = new Label("Birthday:");
            Label addressLabel = new Label("Address:");
            Label phoneNumberLabel = new Label("Phone Number:");
            Label sssNumberLabel = new Label("SSS Number:");
            Label philhealthNumberLabel = new Label("Philhealth Number:");
            Label tinLabel = new Label("TIN:");
            Label pagibigNumberLabel = new Label("Pagibig Number:");
            Label statusLabel = new Label("Status:");
            Label positionLabel = new Label("Position:");
            Label immediateSupervisorLabel = new Label("Immediate Supervisor:");
            Label basicSalaryLabel = new Label("Basic Salary:");
            Label grossSemiMonthlyRateLabel = new Label("Gross Semi-Monthly Rate:");
            Label hourlyRateLabel = new Label("Hourly Rate:");
            Label riceSubsidyLabel = new Label("Rice Subsidy");
            Label phoneAllowanceLabel = new Label("Phone Allowance");
            Label clothingAllowanceLabel = new Label("Clothing Allowance");

            // Create TextFields for each attribute
            TextField firstNameTextField = new TextField();
            TextField lastNameTextField = new TextField();
            TextField birthdayTextField = new TextField();
            TextField addressTextField = new TextField();
            TextField phoneNumberTextField = new TextField();
            TextField sssNumberTextField = new TextField();
            TextField philhealthNumberTextField = new TextField();
            TextField tinTextField = new TextField();
            TextField pagibigNumberTextField = new TextField();
            TextField statusTextField = new TextField();
            TextField positionTextField = new TextField();
            TextField immediateSupervisorTextField = new TextField();
            TextField basicSalaryTextField = new TextField();
            TextField grossSemiMonthlyRateTextField = new TextField();
            TextField hourlyRateTextField = new TextField();
            TextField riceSubsidyTextField = new TextField();
            TextField phoneAllowanceTextField = new TextField();
            TextField clothingAllowanceTextField = new TextField();

            // Inject Values
            lastNameTextField.setText(employee[1]);
            firstNameTextField.setText(employee[2]);
            birthdayTextField.setText(employee[3]);
            addressTextField.setText(employee[4]);
            phoneNumberTextField.setText(employee[5]);
            sssNumberTextField.setText(employee[6]);
            philhealthNumberTextField.setText(employee[7]);
            tinTextField.setText(employee[8]);
            pagibigNumberTextField.setText(employee[9]);
            statusTextField.setText(employee[10]);
            positionTextField.setText(employee[11]);
            immediateSupervisorTextField.setText(employee[12]);
            basicSalaryTextField.setText(employee[13]);
            grossSemiMonthlyRateTextField.setText(employee[17]);
            hourlyRateTextField.setText(employee[18]);
            riceSubsidyTextField.setText(employee[14]);
            phoneAllowanceTextField.setText(employee[15]);
            clothingAllowanceTextField.setText(employee[16]);

            // Create a GridPane to organize the Labels and TextFields
            GridPane gridPane = new GridPane();
            gridPane.setHgap(5); // horizontal gap between elements
            gridPane.setVgap(5); // vertical gap between elements
            gridPane.addRow(0, firstNameLabel, firstNameTextField);
            gridPane.addRow(1, lastNameLabel, lastNameTextField);
            gridPane.addRow(2, birthdayLabel, birthdayTextField);
            gridPane.addRow(3, addressLabel, addressTextField);
            gridPane.addRow(4, phoneNumberLabel, phoneNumberTextField);
            gridPane.addRow(5, sssNumberLabel, sssNumberTextField);
            gridPane.addRow(6, philhealthNumberLabel, philhealthNumberTextField);
            gridPane.addRow(7, tinLabel, tinTextField);
            gridPane.addRow(8, pagibigNumberLabel, pagibigNumberTextField);
            gridPane.addRow(9, statusLabel, statusTextField);
            gridPane.addRow(10, positionLabel, positionTextField);
            gridPane.addRow(11, immediateSupervisorLabel, immediateSupervisorTextField);
            gridPane.addRow(12, basicSalaryLabel, basicSalaryTextField);
            gridPane.addRow(13, grossSemiMonthlyRateLabel, grossSemiMonthlyRateTextField);
            gridPane.addRow(14, hourlyRateLabel, hourlyRateTextField);
            gridPane.addRow(15, riceSubsidyLabel, riceSubsidyTextField);
            gridPane.addRow(16, phoneAllowanceLabel, phoneAllowanceTextField);
            gridPane.addRow(17, clothingAllowanceLabel, clothingAllowanceTextField);

            Employee updatedEmployee = new Employee(Integer.valueOf(
                    employeeTableView.getSelectionModel().getSelectedItem().getEmployeeNumber()),
                    firstNameTextField.getText(), lastNameTextField.getText(),
                    birthdayTextField.getText(),
                    addressTextField.getText(),
                    phoneNumberTextField.getText(),
                    sssNumberTextField.getText(),
                    philhealthNumberTextField.getText(),
                    tinTextField.getText(),
                    pagibigNumberTextField.getText(),
                    statusTextField.getText(),
                    positionTextField.getText(),
                    immediateSupervisorTextField.getText(),
                    Integer.valueOf(basicSalaryTextField.getText().replace(",", "")),
                    Integer.valueOf(grossSemiMonthlyRateTextField.getText().replace(",", "")),
                    Float.valueOf(hourlyRateTextField.getText().replace(",", "")));


            Button saveButton = new Button("Save");
            System.out.println("Saved.");


            Button cancelButton = new Button("Cancel");

            gridPane.addRow(18, cancelButton, saveButton);

            // Create a Scene with the GridPane as its root node
            Scene scene = new Scene(gridPane, 400, 600);

            // Create a new stage
            Stage newStage = new Stage();

            // Set the scene on the new stage and show it
            newStage.setScene(scene);
            newStage.setTitle("Modify Employee Record");
            newStage.show();

            saveButton.setOnAction(event -> {
                try {
                    new CSVEmployeeRepository().updateEmployee(updatedEmployee.getEmployeeNumber(),
                            new String[]{
                                    String.valueOf(employeeTableView.getSelectionModel().getSelectedItem().getEmployeeNumber()),
                                    lastNameTextField.getText(),
                                    firstNameTextField.getText(),
                                    birthdayTextField.getText(),
                                    addressTextField.getText(),
                                    phoneNumberTextField.getText(),
                                    sssNumberTextField.getText(),
                                    philhealthNumberTextField.getText(),
                                    tinTextField.getText(),
                                    pagibigNumberTextField.getText(),
                                    statusTextField.getText(),
                                    positionTextField.getText(),
                                    immediateSupervisorTextField.getText(),
                                    basicSalaryTextField.getText(),
                                    riceSubsidyTextField.getText(),
                                    phoneAllowanceTextField.getText(),
                                    clothingAllowanceTextField.getText(),
                                    grossSemiMonthlyRateTextField.getText(),
                                    hourlyRateTextField.getText(),
                            });
                    // refresh ui
                    initialize(null, null);
                    newStage.close();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });

            cancelButton.setOnAction(event -> {
                newStage.close();
            });
        }
    }

    public void viewEmployeeRecordClicked(ActionEvent actionEvent) throws Exception {
        if (employeeTableView.getSelectionModel().getSelectedItem() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Before selecting \"view employee record,\" please choose\n the employee record.");
            alert.showAndWait();
        }
        else {
            System.out.println(" employee clicked...");
            String[] employee = new CSVEmployeeRepository().getEmployeeRecordByID(
                    employeeTableView.getSelectionModel().getSelectedItem().getEmployeeNumber()
            );

            Label employeeNumberLabel = new Label("Employee No.");
            Label firstNameLabel = new Label("First Name:");
            Label lastNameLabel = new Label("Last Name:");
            Label birthdayLabel = new Label("Birthday:");
            Label addressLabel = new Label("Address:");
            Label phoneNumberLabel = new Label("Phone Number:");
            Label sssNumberLabel = new Label("SSS Number:");
            Label philhealthNumberLabel = new Label("Philhealth Number:");
            Label tinLabel = new Label("TIN:");
            Label pagibigNumberLabel = new Label("Pagibig Number:");
            Label statusLabel = new Label("Status:");
            Label positionLabel = new Label("Position:");
            Label immediateSupervisorLabel = new Label("Immediate Supervisor:");
            Label basicSalaryLabel = new Label("Basic Salary:");
            Label grossSemiMonthlyRateLabel = new Label("Gross Semi-Monthly Rate:");
            Label hourlyRateLabel = new Label("Hourly Rate:");
            Label riceSubsidyLabel = new Label("Rice Subsidy");
            Label phoneAllowanceLabel = new Label("Phone Allowance");
            Label clothingAllowanceLabel = new Label("Clothing Allowance");

            // Create TextFields for each attribute
            TextField employeeNumberTextfield = new TextField();
            TextField firstNameTextField = new TextField();
            TextField lastNameTextField = new TextField();
            TextField birthdayTextField = new TextField();
            TextField addressTextField = new TextField();
            TextField phoneNumberTextField = new TextField();
            TextField sssNumberTextField = new TextField();
            TextField philhealthNumberTextField = new TextField();
            TextField tinTextField = new TextField();
            TextField pagibigNumberTextField = new TextField();
            TextField statusTextField = new TextField();
            TextField positionTextField = new TextField();
            TextField immediateSupervisorTextField = new TextField();
            TextField basicSalaryTextField = new TextField();
            TextField grossSemiMonthlyRateTextField = new TextField();
            TextField hourlyRateTextField = new TextField();
            TextField riceSubsidyTextField = new TextField();
            TextField phoneAllowanceTextField = new TextField();
            TextField clothingAllowanceTextField = new TextField();

            // Inject Values
            employeeNumberTextfield.setText(employee[0]);
            lastNameTextField.setText(employee[1]);
            firstNameTextField.setText(employee[2]);
            birthdayTextField.setText(employee[3]);
            addressTextField.setText(employee[4]);
            phoneNumberTextField.setText(employee[5]);
            sssNumberTextField.setText(employee[6]);
            philhealthNumberTextField.setText(employee[7]);
            tinTextField.setText(employee[8]);
            pagibigNumberTextField.setText(employee[9]);
            statusTextField.setText(employee[10]);
            positionTextField.setText(employee[11]);
            immediateSupervisorTextField.setText(employee[12]);
            basicSalaryTextField.setText(employee[13]);
            grossSemiMonthlyRateTextField.setText(employee[17]);
            hourlyRateTextField.setText(employee[18]);
            riceSubsidyTextField.setText(employee[14]);
            phoneAllowanceTextField.setText(employee[15]);
            clothingAllowanceTextField.setText(employee[16]);

            // Create a GridPane to organize the Labels and TextFields
            GridPane gridPane = new GridPane();
            gridPane.setHgap(5); // horizontal gap between elements
            gridPane.setVgap(5); // vertical gap between elements
            gridPane.addRow(0, employeeNumberLabel, employeeNumberTextfield);
            gridPane.addRow(1, firstNameLabel, firstNameTextField);
            gridPane.addRow(2, lastNameLabel, lastNameTextField);
            gridPane.addRow(3, birthdayLabel, birthdayTextField);
            gridPane.addRow(4, addressLabel, addressTextField);
            gridPane.addRow(5, phoneNumberLabel, phoneNumberTextField);
            gridPane.addRow(6, sssNumberLabel, sssNumberTextField);
            gridPane.addRow(7, philhealthNumberLabel, philhealthNumberTextField);
            gridPane.addRow(8, tinLabel, tinTextField);
            gridPane.addRow(9, pagibigNumberLabel, pagibigNumberTextField);
            gridPane.addRow(10, statusLabel, statusTextField);
            gridPane.addRow(11, positionLabel, positionTextField);
            gridPane.addRow(12, immediateSupervisorLabel, immediateSupervisorTextField);
            gridPane.addRow(13, basicSalaryLabel, basicSalaryTextField);
            gridPane.addRow(14, grossSemiMonthlyRateLabel, grossSemiMonthlyRateTextField);
            gridPane.addRow(15, hourlyRateLabel, hourlyRateTextField);
            gridPane.addRow(16, riceSubsidyLabel, riceSubsidyTextField);
            gridPane.addRow(17, phoneAllowanceLabel, phoneAllowanceTextField);
            gridPane.addRow(18, clothingAllowanceLabel, clothingAllowanceTextField);

            // Create a Scene with the GridPane as its root node
            Scene scene = new Scene(gridPane, 400, 700);

            // Create a new stage
            Stage newStage = new Stage();

            // Set the scene on the new stage and show it
            newStage.setScene(scene);
            newStage.setTitle("View Employee Record");
            newStage.show();
        }
    }

    public void deleteEmployeeRecordClicked(ActionEvent actionEvent) throws Exception {
        try {
            Employee selectedEmployee = employeeTableView.getSelectionModel().getSelectedItem();

            ButtonType buttonType = askSaveCancel("Do you really want to remove this? " + selectedEmployee.getLastName() + ", " + selectedEmployee.getFirstName());
            System.out.println(buttonType.getText());
            if (buttonType.getText().equals("Yes")) {
                new CSVEmployeeRepository().deleteEmployee(selectedEmployee.getEmployeeNumber());
                employeeTableView.getItems().remove(employeeTableView.getSelectionModel().getSelectedItem());
                employeeTableView.refresh();
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No employee selected");
            alert.setContentText("Please select employee record to remove employee");
            alert.showAndWait();
        }
    }

    private ButtonType askSaveCancel(String question) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText(question);
        alert.getButtonTypes().setAll(ButtonType.YES,
                ButtonType.NO);
        return alert.showAndWait().get();
    }

    public void employeesNavClicked(ActionEvent actionEvent) throws IOException {
        SceneController.hrEmployeesListScene(actionEvent);
    }

    public void timesheetsNavClicked(ActionEvent actionEvent) throws IOException {
        SceneController.hrTimesheetsScene(actionEvent);
    }

    public void leaveRequestsNavClicked(ActionEvent actionEvent) throws IOException {
        SceneController.hrLeaveRequestScene(actionEvent);
    }

    public void logoutClicked(ActionEvent actionEvent) throws IOException {
        SceneController.loginScene(actionEvent);
    }

    @SneakyThrows
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.EMPLOYEE_DATA));
        list.remove(0); // remove headers

        ArrayList<Employee> employees = new ArrayList<>();

        for (String[] rowData : list) {
            Employee employee = new Employee(
                    Integer.valueOf(
                            rowData[0]),
                    rowData[1],
                    rowData[2],
                    rowData[3],
                    rowData[4],
                    rowData[5],
                    rowData[6],
                    rowData[7],
                    rowData[8],
                    rowData[9],
                    rowData[10],
                    rowData[11],
                    rowData[12],
                    Integer.parseInt(rowData[13].replace(",", "")),
                    Integer.parseInt(rowData[14].replace(",", "")),
                    Float.parseFloat(rowData[15].replace(",", ""))
            );
            employees.add(employee);
        }
        ObservableList<Employee> observableArrayList = FXCollections.observableArrayList(employees);
        employeeTableView.setItems(observableArrayList);
    }
}
