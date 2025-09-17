package com.example.payrollsystem.util;

import com.example.payrollsystem.model.LeaveType;

public class LeaveRequestParser {

    public static LeaveType parseLeaveType(String type) {
        return switch (type.toUpperCase()) {
            case "EMERGENCY" -> LeaveType.EMERGENCY;
            case "SICK" -> LeaveType.SICK;
            case "VACATION" -> LeaveType.VACATION;
            default -> throw new IllegalArgumentException("Invalid leave type: " + type);
        };
    }
}
