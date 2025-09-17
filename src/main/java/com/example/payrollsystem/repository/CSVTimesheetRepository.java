package com.example.payrollsystem.repository;

import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.CurrentUser;
import com.example.payrollsystem.model.Timesheet;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.util.DateUtil;
import com.example.payrollsystem.util.TimesheetUtil;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CSVTimesheetRepository implements TimesheetRepository {
    @Override
    public void createTimesheet(Timesheet timesheet) {
        String[] timesheetRecord = {
                String.valueOf(timesheet.getEmployeeNumber()),
                timesheet.getLastName(),
                timesheet.getFirstName(),
                DateUtil.dateToString(timesheet.getDate()),
                timesheet.getTimeIn(),
                timesheet.getTimeOut(),
        };

        try {
            // Create a FileWriter object with append mode
            FileWriter fileWriter = new FileWriter(CSVFileNames.TIMESHEETS, true);

            // Create a CSVWriter object with default separator and quote character
            CSVWriter csvWriter = new CSVWriter(fileWriter);

            // Write the new data to the CSV file
            csvWriter.writeNext(timesheetRecord);

            // Close the CSVWriter to ensure all data is flushed and the file is closed properly
            csvWriter.close();

            System.out.println("Data appended successfully.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Timesheet getTimesheetByDate(Date date) throws Exception {
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i)[3].equals(DateUtil.dateToString(date))) {
                return new Timesheet(
                        Integer.valueOf(list.get(i)[0]), list.get(i)[1], list.get(i)[2], DateUtil.stringToDate(list.get(i)[3]), list.get(i)[4], list.get(i)[5]
                );
            }
        }
        return null;
    }


    @Override
    public boolean isTimesheetExist(String strDate, int employeeNumber) throws Exception {
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
        for (int i = 0; i < list.size(); i++) {
            if (strDate.equals(list.get(i)[3]) && String.valueOf(employeeNumber).equals(list.get(i)[0])) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isTimesheetTimeOutZero(int employeeNumber, String strDate) throws Exception {
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
        for (int i = 0; i < list.size(); i++) {
            if (String.valueOf(employeeNumber).equals(list.get(i)[0]) && strDate.equals(list.get(i)[3]) && list.get(i)[5].equals("00:00")) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void modifyTimesheet(int employeeNumber, Date date, String[] updatedTimsheet) throws Exception {
        List<String[]> records = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
        records.remove(0); // Remove the header row

        for (String[] arrTimesheet : records) {
            System.out.println(date);
            System.out.println(DateUtil.stringToDate(arrTimesheet[3]));
            System.out.println(date ==(DateUtil.stringToDate(arrTimesheet[3])));

            boolean isSameDate = DateUtil.stringToDate(DateUtil.dateToString(date)).equals(DateUtil.stringToDate(arrTimesheet[3]));
            boolean isSameEmployeeNumber = (Integer.parseInt(arrTimesheet[0]) == employeeNumber);

            if (isSameEmployeeNumber && isSameDate) {
                // Update the fields of the found record with the new employee data
                System.arraycopy(updatedTimsheet, 0, arrTimesheet, 0, updatedTimsheet.length);
                break; // Exit the loop once the record is updated
            }
        }

        // Write the updated records back to the CSV file
        try (CSVWriter writer = new CSVWriter(new FileWriter(CSVFileNames.TIMESHEETS))) {
            // Write the header row first
            writer.writeNext(new String[]{"Employee #", "Last Name", "First Name", "Date", "Time-in", "Time-out"});
            // Write each updated record
            for (String[] record : records) {
                writer.writeNext(record);
            }
        }
    }

    @Override
    public int getTotalHoursWorked(int employeeNumber, Date startDate, Date endDate) throws Exception {
        List<String[]> timesheets = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
        int totalHoursWorked = 0;
        for (int i = 0; i < timesheets.size(); i++) {
            if (Integer.valueOf(timesheets.get(i)[0]) == employeeNumber) {
                Date timesheetDate = DateUtil.stringToDate(timesheets.get(i)[3]);
                if (startDate.before(timesheetDate) && timesheetDate.before(endDate)) {
                    totalHoursWorked += TimesheetUtil.getHoursWorkedDifference(timesheets.get(i)[4],timesheets.get(i)[5]);
                }
            }
        }
        return totalHoursWorked;
    }

    @Override
    public ArrayList<Timesheet> getInvolvedTimesheets(int employeeNumber, Date payStart, Date payEnd) throws Exception {
        List<String[]> timesheetList = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
        timesheetList.remove(0); // remove headers

        ArrayList<Timesheet> involvedTimesheets = new ArrayList<>();

        for (String[] rowData: timesheetList) {
            Date csvDate = DateUtil.stringToDate(rowData[3]);
            if (employeeNumber==Integer.parseInt(rowData[0]) && csvDate.after(payStart) && csvDate.before(payEnd)) {
                Timesheet timesheet = new Timesheet(Integer.parseInt(rowData[0]),rowData[1],rowData[2],DateUtil.stringToDate(rowData[3]),rowData[4],rowData[5]);
                involvedTimesheets.add(timesheet);
            }
        }
        return involvedTimesheets;
    }

    @Override
    public void deleteTimesheet(int employeeNumber, Date date) throws Exception {
        CSVReader reader2 = new CSVReader(new FileReader(CSVFileNames.TIMESHEETS));
        List<String[]> allElements = reader2.readAll();
        allElements.remove(getTimesheetRowNumber(employeeNumber,date));
        FileWriter sw = new FileWriter(CSVFileNames.TIMESHEETS);
        CSVWriter writer = new CSVWriter(sw);
        writer.writeAll(allElements);
        writer.close();
    }

    @Override
    public int getTimesheetRowNumber(int employeeNumber, Date date) throws Exception {
        int counter = 0;
        List<String[]> timesheetList = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
        timesheetList.remove(0); // remove headers

        for (String[] timesheet: timesheetList) {
            counter++;
            if (Integer.valueOf(timesheet[0]) == employeeNumber && DateUtil.stringToDate(timesheet[3]).equals(date)) {
                break;
            }
        }
        return counter;
    }
}
