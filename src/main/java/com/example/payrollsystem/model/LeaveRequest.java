package com.example.payrollsystem.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@AllArgsConstructor
@Getter
@Setter
public class LeaveRequest {
    private Long leaveRequestID;
    private int employeeNumber;
    private String lastName;
    private String firstName;
    private LeaveType leaveType;
    private Date dateCreated;
    private Date leaveStartDate;
    private Date leaveEndDate;
    private LeaveRequestStatus leaveRequestStatus;
}
