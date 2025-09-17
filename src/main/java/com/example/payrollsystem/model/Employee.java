package com.example.payrollsystem.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Employee {

    private int employeeNumber;
    private String firstName;
    private String lastName;
    private String birthday;
    private String address;
    private String phoneNumber;
    private String sssNumber;
    private String philhealthNumber;
    private String tin;
    private String pagibigNumber;
    private String status;
    private String position;
    private String immediateSupervisor;
    private int basicSalary;
    private int grossSemiMonthlyRate;
    private Float hourlyRate;
}
