package com.example.payrollsystem.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.Getter;

import java.util.Date;

@AllArgsConstructor
public class Timesheet {
    @Getter
    private int employeeNumber;
    @Getter
    private String lastName;
    @Getter
    private String firstName;
    @Getter
    private Date date;
    @Getter
    private String timeIn;
    @Getter
    private String timeOut;
}
