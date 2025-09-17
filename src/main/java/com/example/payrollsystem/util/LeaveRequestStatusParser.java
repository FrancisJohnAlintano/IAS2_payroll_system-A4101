package com.example.payrollsystem.util;

import com.example.payrollsystem.model.LeaveRequestStatus;

public class LeaveRequestStatusParser {
    public static LeaveRequestStatus parseLeaveType(String type) {
        return switch (type.toUpperCase()) {
            case "PENDING" -> LeaveRequestStatus.PENDING;
            case "APPROVED" -> LeaveRequestStatus.APPROVED;
            case "DISAPPROVED" -> LeaveRequestStatus.DISAPPROVED;
            default -> throw new IllegalArgumentException("Invalid leave status type: " + type);
        };
    }
}

