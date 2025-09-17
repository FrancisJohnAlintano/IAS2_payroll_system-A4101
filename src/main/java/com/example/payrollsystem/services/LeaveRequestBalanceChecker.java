package com.example.payrollsystem.services;

import com.example.payrollsystem.model.LeaveRequest;
import com.example.payrollsystem.util.DateUtil;
import lombok.Getter;

import java.util.ArrayList;


@Getter
public class LeaveRequestBalanceChecker {

    private ArrayList<LeaveRequest> leaveRequests;
    private int emergencyBalance = 0;
    private int sickBalance = 0;
    private int vacationBalance = 0;

    public LeaveRequestBalanceChecker(ArrayList<LeaveRequest> leaveRequests) {
        this.leaveRequests = leaveRequests;

        for (LeaveRequest leaveRequest : leaveRequests) {
            if (isLeaveRequestStatusApproved(leaveRequest)) {
                int consumedLeaveCredits = DateUtil.getDayDifference(leaveRequest.getLeaveStartDate(), leaveRequest.getLeaveEndDate());

                switch (leaveRequest.getLeaveType()) {
                    case EMERGENCY -> this.emergencyBalance += consumedLeaveCredits;
                    case SICK -> this.sickBalance += consumedLeaveCredits;
                    case VACATION -> this.vacationBalance += consumedLeaveCredits;
                }
            }
        }
    }

    public boolean isLeaveRequestStatusApproved(LeaveRequest leaveRequest) {
        return leaveRequest.getLeaveRequestStatus().toString().equals("APPROVED");
    }
}
