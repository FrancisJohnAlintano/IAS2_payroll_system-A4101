package com.example.payrollsystem.model;

import com.example.payrollsystem.util.TimesheetUtil;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Date;

@Getter
public class GrossSalary {
    /**
     * -- GETTER --
     * This attributes will get the total hours worked of employee based on specified start pay period and end pay period
     */
    Date startPayPeriod;
    Date endPayPeriod;
    Float hourlyRate;
    ArrayList<Timesheet> timesheetsRecord;

    public GrossSalary(Date startPayPeriod, Date endPayPeriod, Float hourlyRate, ArrayList<Timesheet> attendanceRecord) {
        this.startPayPeriod = startPayPeriod;
        this.endPayPeriod = endPayPeriod;
        this.hourlyRate = hourlyRate;
        this.timesheetsRecord = attendanceRecord;
    }

    public double calculateSalary() {
        return (getTimesheetsTotalHoursWorked() * hourlyRate);
    }

    public double getTimesheetsTotalHoursWorked() {
        int totalHoursWorkedCounter = 0;
        for (Timesheet timesheet : this.timesheetsRecord) {
            totalHoursWorkedCounter += TimesheetUtil.getHoursWorkedDifference(timesheet.getTimeIn(), timesheet.getTimeOut());
        }
        return totalHoursWorkedCounter;
    }

    public int countNonZeroTimeSheets() {
        return (int) timesheetsRecord.stream()
                .filter(timesheet -> Integer.parseInt(timesheet.getTimeIn()) > 0 && Integer.parseInt(timesheet.getTimeOut()) > 0)
                .count();
    }

}
