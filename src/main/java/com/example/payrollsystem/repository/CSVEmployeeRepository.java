package com.example.payrollsystem.repository;

import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.Allowance;
import com.example.payrollsystem.model.Employee;
import com.example.payrollsystem.path.CSVFileNames;
import com.opencsv.CSVWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CSVEmployeeRepository implements EmployeeRepository {

    @Override
    public int getEmployeeNumberRowline(int employeeNumber) throws Exception {
        int rowLineCounter = 1;

        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.EMPLOYEE_DATA));
        list.remove(0); // remove the headers

        for (String[] rowData: list) {
            int csvEmployeeNumber = Integer.parseInt(rowData[0]);
            if (employeeNumber == csvEmployeeNumber) {
                return rowLineCounter;
            }
            rowLineCounter++;
        }
        return 0;
    }

    @Override
    public void createEmployee(Employee employee, Allowance allowance) throws RuntimeException, IOException {

        String[] employeeRecord = {
                String.valueOf(employee.getEmployeeNumber()),
                employee.getLastName(),
                employee.getFirstName(),
                (employee.getBirthday()),
                employee.getAddress(),
                employee.getPhoneNumber(),
                employee.getSssNumber(),
                employee.getPhilhealthNumber(),
                employee.getTin(),
                employee.getPagibigNumber(),
                employee.getStatus(),
                employee.getPosition(),
                employee.getImmediateSupervisor(),
                String.valueOf(employee.getBasicSalary()),
                String.valueOf(allowance.getRiceSubsidy()),
                String.valueOf(allowance.getPhoneAllowance()),
                String.valueOf(allowance.getClothingAllowance()),
                String.valueOf(employee.getGrossSemiMonthlyRate()),
                String.valueOf(employee.getHourlyRate()),
        };

        try {
            // Create a FileWriter object with append mode
            FileWriter fileWriter = new FileWriter(CSVFileNames.EMPLOYEE_DATA, true);

            // Create a CSVWriter object with default separator and quote character
            CSVWriter csvWriter = new CSVWriter(fileWriter);

            // Write the new data to the CSV file
            csvWriter.writeNext(employeeRecord);

            // Close the CSVWriter to ensure all data is flushed and the file is closed properly
            csvWriter.close();

            System.out.println("Data appended successfully.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void createMultipleEmployee(ArrayList<Employee> employees) {

    }

    @Override
    public String[] getEmployeeRecordByID(int employeeID) throws Exception {
        List<String[]> records = CSVUtil.readAllLines(Path.of(CSVFileNames.EMPLOYEE_DATA));
        records.remove(0);// removing the headers

        return records.stream()
                .filter(record -> Integer.parseInt(record[0]) == employeeID)
                .findFirst()
                .orElse(null);
    }

    @Override
    public String[] getEmployeeRecord(String[] employeeDetails) {
        return new String[0];
    }

    @Override
    public Employee getEmployeeRecord(Employee employee) {
        return null;
    }

    @Override
    public boolean isEmployeeExist(String employeeNumber) {
        return false;
    }

    @Override
    public void updateEmployee(int employeeNumber, String[] newEmployeeData) throws Exception {
        List<String[]> records = CSVUtil.readAllLines(Path.of(CSVFileNames.EMPLOYEE_DATA));
        records.remove(0); // Remove the header row

        for (String[] record : records) {
            if (Integer.parseInt(record[0]) == employeeNumber) {
                // Update the fields of the found record with the new employee data
                System.arraycopy(newEmployeeData, 0, record, 0, newEmployeeData.length);
                break; // Exit the loop once the record is updated
            }
            System.out.println(record.toString());
        }

        // Write the updated records back to the CSV file
        try (CSVWriter writer = new CSVWriter(new FileWriter(CSVFileNames.EMPLOYEE_DATA))) {
            // Write the header row first
            writer.writeNext(new String[]{"Employee #", "Last Name", "First Name", "Birthday", "Address", "Phone Number", "SSS #", "Philhealth #", "TIN #", "Pag-ibig #", "Status", "Position", "Immediate Supervisor", "Basic Salary", "Rice Subsidy", "Phone Allowance", "Clothing Allowance", "Gross Semi-monthly Rate", "Hourly Rate"});
            // Write each updated record
            for (String[] record : records) {
                writer.writeNext(record);
            }
        }
    }


    @Override
    public void updateEmployeeByID(int employeeID, String[] Employee) {

    }

    @Override
    public void deleteEmployee(int employeeNumber) throws Exception {

        List<String[]> allElements = CSVUtil.readAllLines(Path.of(CSVFileNames.EMPLOYEE_DATA));
        allElements.remove(new CSVEmployeeRepository().getEmployeeNumberRowline(employeeNumber));
        FileWriter sw = new FileWriter(CSVFileNames.EMPLOYEE_DATA);
        CSVWriter writer = new CSVWriter(sw);
        // Add headers

        writer.writeAll(allElements);
        writer.close();
    }

    @Override
    public void deleteMultipleEmployee(ArrayList<Integer> rowsToDelete) {

    }

    @Override
    public void clearAllEmployees() {

    }
}
