package com.example.payrollsystem.controller.employee;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.CurrentUser;
import com.example.payrollsystem.model.LeaveRequest;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.util.DateUtil;
import com.example.payrollsystem.util.LeaveRequestParser;
import com.example.payrollsystem.util.LeaveRequestStatusParser;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;


import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import lombok.SneakyThrows;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class LeaveRequestController implements Initializable {

    @FXML
    private Button leaveRequestClicked;

    @FXML
    private TableView<LeaveRequest> leaveRequestTableView;

    @FXML
    private Button payslipClicked;

    @FXML
    private Button profileClicked;

    @FXML
    private TableColumn<Date, LeaveRequest> tc_dateCreated;

    @FXML
    private TableColumn<String, LeaveRequest> tc_employeeNumber;

    @FXML
    private TableColumn<String, LeaveRequest> tc_endDate;

    @FXML
    private TableColumn<String, LeaveRequest> tc_firstName;

    @FXML
    private TableColumn<String, LeaveRequest> tc_lastName;

    @FXML
    private TableColumn<Integer, LeaveRequest> tc_leaveType;

    @FXML
    private TableColumn<Integer, LeaveRequest> tc_leaveRequestNumber;

    @FXML
    private TableColumn<Integer, LeaveRequest> tc_startStartDate;

    @FXML
    private TableColumn<Integer, LeaveRequest> tc_status;

    @FXML
    private TextField tf_search;

    @FXML
    private Button timesheetClicked;

    @FXML
    private Label lbl_emergencyNumber;

    @FXML
    private Label lbl_sickNumber;

    @FXML
    private Label lbl_vacationNumber;


    @FXML
    void logoutClicked(ActionEvent event) throws IOException {
        SceneController.loginScene(event);
    }

    @FXML
    void searchClicked(ActionEvent event) throws Exception {
        String searchText = tf_search.getText().toLowerCase();
        // Reset the leave request summary
        lbl_emergencyNumber.setText("0");
        lbl_sickNumber.setText("0");
        lbl_vacationNumber.setText("0");

        // Clear data table view
        leaveRequestTableView.getItems().clear();

        // Add timesheets to arraylist
        ArrayList<LeaveRequest> leaveRequests = new ArrayList<>();
        // Remove the headers
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        list.remove(0);
        for (String[] rowData : list) {
            leaveRequests.add(new LeaveRequest(
                    Long.parseLong(rowData[0]), Integer.parseInt(rowData[1]), rowData[2], rowData[3], LeaveRequestParser.parseLeaveType(rowData[4]), DateUtil.stringToDate(rowData[5]), DateUtil.stringToDate(rowData[6]), DateUtil.stringToDate(rowData[7]), LeaveRequestStatusParser.parseLeaveType(rowData[8])
            ));
        }

        // Filter data based on search text
        for (LeaveRequest item : leaveRequests) {
            if (CurrentUser.getEmployeeNumber() == item.getEmployeeNumber() && item.getDateCreated().toString().toLowerCase().contains(searchText)) {
                leaveRequestTableView.getItems().add(item);
            }
        }
        // Set timesheet count
        refreshLeaveRequestSummary();
    }

    @FXML
    void submitLeaveRequestClicked(ActionEvent event) throws IOException {
        SceneController.submitLeaveScene(event);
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

    @SneakyThrows
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // We will set the text field to current year
        tf_search.setText(DateUtil.getYear(new Date()));

        // Get the leave records for csv
        List<String[]> leaveRecords = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        // remove headers
        leaveRecords.remove(0);

        // We will store here the leave requests
        ArrayList<LeaveRequest> leaveRequests = new ArrayList<>();

        for (String[] rowData : leaveRecords) {
            LeaveRequest leaveRequest = new LeaveRequest(Long.parseLong(rowData[0]), Integer.parseInt(rowData[1]), rowData[2], rowData[3], LeaveRequestParser.parseLeaveType(rowData[4]), DateUtil.stringToDate(rowData[5]), DateUtil.stringToDate(rowData[6]), DateUtil.stringToDate(rowData[7]), LeaveRequestStatusParser.parseLeaveType(rowData[8]));
            if ((CurrentUser.getEmployeeNumber() == leaveRequest.getEmployeeNumber()) && (DateUtil.getYear(leaveRequest.getDateCreated()).equals(tf_search.getText()))) {
                leaveRequests.add(leaveRequest);
            }
        }

        ObservableList<LeaveRequest> list = FXCollections.observableArrayList(leaveRequests);

        leaveRequestTableView.setItems(list);

        refreshLeaveRequestSummary();

        // Add Search Text Field Listener
        tf_search.textProperty().addListener((observable, oldValue, newValue) -> {
            System.out.println("textfield changed from " + oldValue + " to " + newValue);
            try {
                searchClicked(new ActionEvent());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void refreshLeaveRequestSummary() {
        for (LeaveRequest leaveRequest : leaveRequestTableView.getItems()) {
            if (leaveRequest.getDateCreated().toString().contains(tf_search.getText()) && leaveRequest.getLeaveRequestStatus().toString().equals("APPROVED")) {
                switch (leaveRequest.getLeaveType()) {
                    case EMERGENCY -> {
                        int emergencyNumber = Integer.parseInt(lbl_emergencyNumber.getText());
                        int leaveDateDifference = DateUtil.getDayDifference(leaveRequest.getLeaveStartDate(), leaveRequest.getLeaveEndDate());
                        lbl_emergencyNumber.setText(String.valueOf(emergencyNumber + leaveDateDifference));
                    }
                    case SICK -> {
                        int sickNumber = Integer.parseInt(lbl_sickNumber.getText());
                        int leaveDateDifference = DateUtil.getDayDifference(leaveRequest.getLeaveStartDate(), leaveRequest.getLeaveEndDate());
                        lbl_sickNumber.setText(String.valueOf(sickNumber + leaveDateDifference));
                    }
                    case VACATION -> {
                        int vacationNumber = Integer.parseInt(lbl_vacationNumber.getText());
                        int leaveDateDifference = DateUtil.getDayDifference(leaveRequest.getLeaveStartDate(), leaveRequest.getLeaveEndDate());
                        lbl_vacationNumber.setText(String.valueOf(vacationNumber + leaveDateDifference));
                    }
                }
            }
        }
    }
}
