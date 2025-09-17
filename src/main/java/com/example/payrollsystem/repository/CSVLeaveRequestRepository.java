package com.example.payrollsystem.repository;

import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.LeaveRequest;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.util.DateUtil;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.text.ParseException;
import java.util.List;

public class CSVLeaveRequestRepository implements LeaveRequestRepository {
    @Override
    public void createLeaveRequest(LeaveRequest leaveRequest) throws ParseException {
        String[] leaveRequestRecord = {
                String.valueOf(leaveRequest.getLeaveRequestID()),
                String.valueOf(leaveRequest.getEmployeeNumber()),
                leaveRequest.getLastName(),
                leaveRequest.getFirstName(),
                leaveRequest.getLeaveType().toString(),
                DateUtil.dateToString(leaveRequest.getDateCreated()),
                DateUtil.dateToString(leaveRequest.getLeaveStartDate()),
                DateUtil.dateToString(leaveRequest.getLeaveEndDate()),
                leaveRequest.getLeaveRequestStatus().toString()
        };

        try {
            // Create a FileWriter object with append mode
            FileWriter fileWriter = new FileWriter(CSVFileNames.LEAVE_PATH, true);

            // Create a CSVWriter object with default separator and quote character
            CSVWriter csvWriter = new CSVWriter(fileWriter);

            // Write the new data to the CSV file
            csvWriter.writeNext(leaveRequestRecord);

            // Close the CSVWriter to ensure all data is flushed and the file is closed properly
            csvWriter.close();

            System.out.println("Data appended successfully.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateLeaveRequest(Long leaveRequestID, String[] leaveRequestData) throws Exception {
        List<String[]> records = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        records.remove(0); // Remove the header row

        for (String[] record : records) {
            if (Long.parseLong(record[0]) == leaveRequestID) {
                // Update the fields of the found record with the new employee data
                System.arraycopy(leaveRequestData, 0, record, 0, leaveRequestData.length);
                break; // Exit the loop once the record is updated
            }
            System.out.println(record.toString());
        }

        // Write the updated records back to the CSV file
        try (CSVWriter writer = new CSVWriter(new FileWriter(CSVFileNames.LEAVE_PATH))) {
            // Write the header row first
            writer.writeNext(new String[]{"Leave Request #", "Employee #", "Last Name", "First Name", "Leave Type", "Date Created", "Start-date", "End-date", "Status"});
            // Write each updated record
            for (String[] record : records) {
                writer.writeNext(record);
            }
        }
        System.out.println("Updated successfully");
    }

    @Override
    public int getLeaveRequestRowLineNumber(Long leaveRequestID) throws Exception {
        int rowLineCounter = 1;

        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        list.remove(0); // remove the headers

        for (String[] rowData : list) {
            long csvEmployeeNumber = Long.parseLong(rowData[0]);
            if (leaveRequestID == csvEmployeeNumber) {
                return rowLineCounter;
            }
            rowLineCounter++;
        }
        return 0;
    }

    @Override
    public void deleteLeaveRequest(Long leaveRequestID) throws Exception {
        List<String[]> allElements = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        allElements.remove(getLeaveRequestRowLineNumber(leaveRequestID));
        FileWriter sw = new FileWriter(CSVFileNames.LEAVE_PATH);
        CSVWriter writer = new CSVWriter(sw);
        writer.writeAll(allElements);
        writer.close();
    }

    @Override
    public String[] viewLeaveRequest(int leaveRequestID) throws Exception {
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        list.remove(0); // remove the header

        for (String[] rowData : list) {

            int csvLeaveRequestID = Integer.parseInt(rowData[0]);

            if (leaveRequestID == csvLeaveRequestID) {
                return rowData;
            }
        }
        return null;
    }

    @Override
    public Long generateLeaveRequestID() throws Exception {
        // Create a CSVReader object
        CSVReader csvReader = new CSVReader(new FileReader(CSVFileNames.LEAVE_PATH));

        String[] lastLine = null;
        String[] nextLine;
        // Iterate through the lines until reaching the end of the file
        while ((nextLine = csvReader.readNext()) != null) {
            lastLine = nextLine;
        }

        // Close the CSVReader
        csvReader.close();

        // Return the last line read from the CSV file

        return Long.parseLong(lastLine[0]) + 1; // auto increment
    }
}
