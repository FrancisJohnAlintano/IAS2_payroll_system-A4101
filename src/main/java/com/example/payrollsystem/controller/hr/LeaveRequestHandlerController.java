package com.example.payrollsystem.controller.hr;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.*;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.repository.CSVLeaveRequestRepository;
import com.example.payrollsystem.util.DateUtil;
import com.example.payrollsystem.util.LeaveRequestParser;
import com.example.payrollsystem.util.LeaveRequestStatusParser;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import lombok.SneakyThrows;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.*;

public class LeaveRequestHandlerController implements Initializable {

    @FXML
    private ComboBox<LeaveRequestStatus> cb_leaveType;

    @FXML
    private TableView<LeaveRequest> leaveRequestTableView;

    @FXML
    private TableColumn<Date, LeaveRequest> tc_dateCreated;

    @FXML
    private TableColumn<Integer, LeaveRequest> tc_employeeNumber;

    @FXML
    private TableColumn<Date, LeaveRequest> tc_endDate;

    @FXML
    private TableColumn<String, LeaveRequest> tc_firstName;

    @FXML
    private TableColumn<String, LeaveRequest> tc_lastName;

    @FXML
    private TableColumn<Long, LeaveRequest> tc_leaveRequestNumber;

    @FXML
    private TableColumn<LeaveType, LeaveRequest> tc_leaveType;

    @FXML
    private TableColumn<Date, LeaveRequest> tc_startStartDate;

    @FXML
    private TableColumn<LeaveRequestStatus, LeaveRequest> tc_status;

    @FXML
    private TextField tf_search;

    @SneakyThrows
    @FXML
    void approvedClicked(ActionEvent event) {
        LeaveRequest selectedLeaveRequest = leaveRequestTableView.getSelectionModel().getSelectedItem();
        /**
         * Leave Request #.,Employee #,Last Name,First Name,Leave Type,Date Created,Start-date,End-date,Status
         */
        String[] updatedLeaveRequest = {
                String.valueOf(selectedLeaveRequest.getLeaveRequestID()),
                String.valueOf(selectedLeaveRequest.getEmployeeNumber()),
                selectedLeaveRequest.getLastName(),
                selectedLeaveRequest.getFirstName(),
                String.valueOf(selectedLeaveRequest.getLeaveType()),
                DateUtil.dateToString(selectedLeaveRequest.getDateCreated()),
                DateUtil.dateToString(selectedLeaveRequest.getLeaveStartDate()),
                DateUtil.dateToString(selectedLeaveRequest.getLeaveEndDate()),
                String.valueOf(LeaveRequestStatus.APPROVED)
        };

        // update selected leave request to approved
        new CSVLeaveRequestRepository().updateLeaveRequest(selectedLeaveRequest.getLeaveRequestID(),
                updatedLeaveRequest);

        // refresh tableview
        initialize(null, null);
    }

    @SneakyThrows
    @FXML
    void disapprovedClicked(ActionEvent event) {
        LeaveRequest selectedLeaveRequest = leaveRequestTableView.getSelectionModel().getSelectedItem();

        /**
         * Leave Request #.,Employee #,Last Name,First Name,Leave Type,Date Created,Start-date,End-date,Status
         */
        String[] updatedLeaveRequest = {
                String.valueOf(selectedLeaveRequest.getLeaveRequestID()),
                String.valueOf(selectedLeaveRequest.getEmployeeNumber()),
                selectedLeaveRequest.getLastName(),
                selectedLeaveRequest.getFirstName(),
                String.valueOf(selectedLeaveRequest.getLeaveType()),
                DateUtil.dateToString(selectedLeaveRequest.getDateCreated()),
                DateUtil.dateToString(selectedLeaveRequest.getLeaveStartDate()),
                DateUtil.dateToString(selectedLeaveRequest.getLeaveEndDate()),
                String.valueOf(LeaveRequestStatus.DISAPPROVED)
        };

        // update selected leave request to approved
        new CSVLeaveRequestRepository().updateLeaveRequest(selectedLeaveRequest.getLeaveRequestID(),
                updatedLeaveRequest);

        // refresh tableview
        initialize(null, null);
    }

    @FXML
    void employeesNavClicked(ActionEvent event) throws IOException {
        SceneController.employeeScene(event);
    }

    @FXML
    void leaveRequestsNavClicked(ActionEvent event) throws IOException {
        SceneController.hrEmployeesListScene(event);
    }

    @FXML
    void logoutClicked(ActionEvent event) throws IOException {
        SceneController.loginScene(event);
    }

    @FXML
    void searchClicked(ActionEvent event) {
        System.out.println("Search in progress...");
    }

    @FXML
    void timesheetsNavClicked(ActionEvent event) throws IOException {
        SceneController.hrTimesheetsScene(event);
    }

    @SneakyThrows(Exception.class)
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // In default the pending status will be our chosen type
        cb_leaveType.setValue(LeaveRequestStatus.PENDING);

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
            if ((DateUtil.getYear(leaveRequest.getDateCreated()).equals(tf_search.getText())) && leaveRequest.getLeaveRequestStatus().equals(cb_leaveType.getValue())) {
                leaveRequests.add(leaveRequest);
            }
        }

        ObservableList<LeaveRequest> list = FXCollections.observableArrayList(leaveRequests);

        leaveRequestTableView.setItems(list);
    }

    public void cb_clicked(ActionEvent event) throws Exception {
        System.out.println("Selected option: " + cb_leaveType.getSelectionModel().getSelectedItem().toString());
        // Get the leave records for csv
        List<String[]> leaveRecords = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        // remove headers
        leaveRecords.remove(0);

        // We will store here the leave requests
        ArrayList<LeaveRequest> leaveRequests = new ArrayList<>();

        for (String[] rowData : leaveRecords) {
            LeaveRequest leaveRequest = new LeaveRequest(Long.parseLong(rowData[0]), Integer.parseInt(rowData[1]), rowData[2], rowData[3], LeaveRequestParser.parseLeaveType(rowData[4]), DateUtil.stringToDate(rowData[5]), DateUtil.stringToDate(rowData[6]), DateUtil.stringToDate(rowData[7]), LeaveRequestStatusParser.parseLeaveType(rowData[8]));
            if ((DateUtil.getYear(leaveRequest.getDateCreated()).equals(tf_search.getText())) && leaveRequest.getLeaveRequestStatus().equals(cb_leaveType.getValue())
                    && leaveRequest.getLeaveRequestStatus().toString().equals(rowData[8])) {
                leaveRequests.add(leaveRequest);
            }
        }

        ObservableList<LeaveRequest> list = FXCollections.observableArrayList(leaveRequests);

        leaveRequestTableView.setItems(list);

        tf_search.textProperty().addListener((observable, oldValue, newValue) -> {
            searchClicked(new ActionEvent());
        });
    }
}
