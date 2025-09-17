package com.example.payrollsystem.controller.employee;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.*;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.repository.CSVEmployeeRepository;
import com.example.payrollsystem.repository.CSVLeaveRequestRepository;
import com.example.payrollsystem.services.LeaveRequestBalanceChecker;
import com.example.payrollsystem.util.DateUtil;
import com.example.payrollsystem.util.LeaveRequestParser;
import com.example.payrollsystem.util.LeaveRequestStatusParser;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SubmitLeaveRequestController {

    @FXML
    private ComboBox<?> cb_leaveType;

    @FXML
    private DatePicker dp_endDate;

    @FXML
    private DatePicker dp_startDate;

    @FXML
    void cancelClicked(ActionEvent event) throws IOException {
        SceneController.leavesScene(event);
    }

    @FXML
    void submitClicked(ActionEvent event) throws Exception {
        // Create Leave request;
        String[] employee = new CSVEmployeeRepository().getEmployeeRecordByID(CurrentUser.getEmployeeNumber());

        LeaveRequest leaveRequest = new LeaveRequest(new CSVLeaveRequestRepository().generateLeaveRequestID(), CurrentUser.getEmployeeNumber(), employee[1], employee[2], LeaveRequestParser.parseLeaveType(cb_leaveType.getSelectionModel().getSelectedItem().toString()), new Date(), DateUtil.stringToDate(dp_startDate.getValue().toString()), DateUtil.stringToDate(dp_endDate.getValue().toString()), LeaveRequestStatus.PENDING);
        // Get leave credits balance
        int balance = checkLeaveTypeBalance(LeaveRequestParser.parseLeaveType(cb_leaveType.getSelectionModel().getSelectedItem().toString()));
        // Get total days of leave
        int consumedDays = DateUtil.getDayDifference(leaveRequest.getLeaveStartDate(), leaveRequest.getLeaveEndDate());
        // Add leave request balance and total days of leave to be submitted
        int totalLeaveConsumed = balance + consumedDays;
        // Save the leave request as pending if has enough leave credits balance

        if (totalLeaveConsumed <= getLeaveTypeConstants(leaveRequest.getLeaveType())) {
            System.out.println("Saved.");
            new CSVLeaveRequestRepository().createLeaveRequest(leaveRequest);
            SceneController.leavesScene(event);
        } else {
            System.out.println("Not saved");
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Leave Request Not Saved");
            alert.setContentText("You have exceeded the maximum allowed leaves for this type.");
            alert.showAndWait();
        }
    }

    public int checkLeaveTypeBalance(LeaveType leaveType) throws Exception {
        LeaveRequestBalanceChecker leaveRequestBalanceChecker = new LeaveRequestBalanceChecker(getLeaveRequests());
        return switch (leaveType) {
            case EMERGENCY -> leaveRequestBalanceChecker.getEmergencyBalance();
            case SICK -> leaveRequestBalanceChecker.getSickBalance();
            case VACATION -> leaveRequestBalanceChecker.getVacationBalance();
        };
    }

    public int getLeaveTypeConstants(LeaveType leaveType) {
        switch (leaveType) {
            case EMERGENCY -> {
                return LeaveConstants.MAX_EMERGENCY_LEAVE;
            }
            case SICK -> {
                return LeaveConstants.MAX_SICK_LEAVE;
            }
            case VACATION -> {
                return LeaveConstants.MAX_VACATION_LEAVE;
            }
        }
        return 0;
    }

    public ArrayList<LeaveRequest> getLeaveRequests() throws Exception {
        ArrayList<LeaveRequest> leaveRequests = new ArrayList<>();
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        list.remove(0); // remove headers
        for (String[] rowData : list) {
            if (Integer.parseInt(rowData[1]) == CurrentUser.getEmployeeNumber() && DateUtil.getYear(DateUtil.stringToDate(rowData[5])).equals("2024")) {
                leaveRequests.add(new LeaveRequest(
                        Long.parseLong(rowData[0]),
                        Integer.parseInt(rowData[1]),
                        rowData[2],
                        rowData[3],
                        LeaveRequestParser.parseLeaveType(rowData[4]),
                        DateUtil.stringToDate(rowData[5]),
                        DateUtil.stringToDate(rowData[6]), DateUtil.stringToDate(rowData[7]), LeaveRequestStatusParser.parseLeaveType(rowData[8])
                ));
            }
        }
        return leaveRequests;
    }
}
