package com.example.payrollsystem.model;

import com.example.payrollsystem.model.Employee;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;


@Getter
public class User extends Employee {
    private String username;
    private String password;


    public User(int employeeID, String firstName, String lastName, String birthday, String address, String phoneNumber, String sssNumber, String philhealthNumber, String tin, String pagibigNumber, String status, String position, String immediateSupervisor, int basicSalary, int grossSemiMonthlyRate, Float hourlyRate, String username, String password) {
        super(employeeID, firstName, lastName, birthday, address, phoneNumber, sssNumber, philhealthNumber, tin, pagibigNumber, status, position, immediateSupervisor, basicSalary, grossSemiMonthlyRate, hourlyRate);
        this.username = username;
        this.password = password;
    }
}
