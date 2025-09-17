package com.example.payrollsystem.repository;

import com.example.payrollsystem.model.LeaveRequest;

import java.text.ParseException;

public interface LeaveRequestRepository {
    void createLeaveRequest(LeaveRequest leaveRequest) throws ParseException;

    void updateLeaveRequest(Long leaveRequestID, String[] leaveRequestData) throws Exception;

    int getLeaveRequestRowLineNumber(Long leaveRequestID) throws Exception;

    void deleteLeaveRequest(Long leaveRequestID) throws Exception;

    String [] viewLeaveRequest(int leaveRequestID) throws Exception;

    Long generateLeaveRequestID() throws Exception;
}
