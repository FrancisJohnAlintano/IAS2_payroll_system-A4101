package com.example.payrollsystem.repository;

import com.example.payrollsystem.model.Timesheet;
import com.opencsv.exceptions.CsvException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public interface TimesheetRepository {
    void createTimesheet(Timesheet timesheet);

    Timesheet getTimesheetByDate(Date date) throws Exception;

    boolean isTimesheetExist(String strDate, int employeeNumber) throws Exception;

    boolean isTimesheetTimeOutZero(int employeeNumber, String strDate) throws Exception;


    void modifyTimesheet(int employeeNumber, Date date, String[] updatedTimsheet) throws Exception;

    int getTotalHoursWorked(int employeeNumber, Date startDate, Date endDate) throws Exception;

    ArrayList<Timesheet> getInvolvedTimesheets(int employeeNumber, Date payStart, Date payEnd) throws Exception;

    void deleteTimesheet(int employeeNumber, Date date) throws Exception;

    int getTimesheetRowNumber(int employeeNumber, Date date) throws Exception;
}
