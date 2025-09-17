package com.example.payrollsystem.repository;

import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.*;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.util.DateUtil;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CSVPayslipRepository implements PayslipRepository {

    @Override
    public int generatePayslipNumber() throws IOException, CsvValidationException {
        try {
            // Create a CSVReader object
            CSVReader csvReader = new CSVReader(new FileReader(CSVFileNames.PAYSLIP_PATH));

            String[] lastLine = null;
            String[] nextLine;
            // Iterate through the lines until reaching the end of the file
            while ((nextLine = csvReader.readNext()) != null) {
                lastLine = nextLine;
            }

            // Close the CSVReader
            csvReader.close();

            // Return the last line read from the CSV file
            int lastPayslipNumber = Integer.parseInt(lastLine[0]);
            lastPayslipNumber++;
            return lastPayslipNumber; // auto increment
        }
        catch (Exception e) {
            return 0;
        }
    }

    @Override
    public Payslip getPayslipByPayslipNumber(int payslipNumber) throws Exception {
        List<String[]> payslips = CSVUtil.readAllLines(Path.of(CSVFileNames.PAYSLIP_PATH));
        payslips.remove(0); // remove headers

        for (String[] rowData : payslips) {
            int csvPayslipNumber = Integer.parseInt(rowData[0]);
            if (payslipNumber == csvPayslipNumber) {

                int employeeNumber = Integer.parseInt(rowData[1]);

                String[] employeeData = new CSVEmployeeRepository().getEmployeeRecordByID(employeeNumber);
                Date periodStartDate = DateUtil.stringToDate(rowData[2]);
                Date periodEndDate = DateUtil.stringToDate(rowData[3]);

                System.out.println(periodStartDate.toString() + "%%" + periodEndDate.toString());
                Float hourlyRate = Float.valueOf(rowData[6]);

                ArrayList<Timesheet> timesheets = new CSVTimesheetRepository().getInvolvedTimesheets(employeeNumber, periodStartDate, periodEndDate);

                GrossSalary grossSalary = new GrossSalary(periodStartDate, periodEndDate, hourlyRate, timesheets);
                Deduction deduction = new Deduction(Double.parseDouble(rowData[13]), grossSalary.calculateSalary());
                NetSalary netSalary = new NetSalary(periodStartDate, periodEndDate, hourlyRate, timesheets, deduction);
                Allowance benefits = new Allowance(Integer.parseInt(employeeData[14].replace(",", "")), Integer.valueOf(employeeData[15].replace(",", "")), Integer.valueOf(employeeData[16].replace(",", "")));

                Payslip payslip = new Payslip(csvPayslipNumber, employeeNumber, grossSalary, netSalary, benefits);

                payslip.displayEmployeePayslip();

                return payslip;
            }
        }
        return null;
    }


    @Override
    public void createPayslip(Payslip payslip) throws Exception {
        int employeeNumber = payslip.getEmployeeNumber();
        String[] employeeData = new CSVEmployeeRepository().getEmployeeRecordByID(employeeNumber);
        System.out.println(employeeData.length);

        String[] payslipRecord = {
                String.valueOf(payslip.getPayslipNumber()), // payslip number
                String.valueOf(payslip.getEmployeeNumber()), // employee number
                DateUtil.dateToString(payslip.getStartPayDate()), // start pay date
                DateUtil.dateToString(payslip.getEndPayDate()), // end pay date
                employeeData[11], // position
                employeeData[13], // basic salary
                employeeData[18], // hourly rate
                String.valueOf(payslip.getTotalHoursWorked()),
                String.valueOf(payslip.getGrossIncome()),
                String.valueOf(payslip.getRiceSubsidy()),
                String.valueOf(payslip.getPhoneAllowance()),
                String.valueOf(payslip.getClothingAllowance()),
                String.valueOf(payslip.getDeductionSSS()),
                String.valueOf(payslip.getDeductionPHILHEALTH()),
                String.valueOf(payslip.getWithheldTax()),
        };

        try {
            // Create a FileWriter object with append mode
            FileWriter fileWriter = new FileWriter(CSVFileNames.PAYSLIP_PATH, true);

            // Create a CSVWriter object with default separator and quote character
            CSVWriter csvWriter = new CSVWriter(fileWriter);

            // Write the new data to the CSV file
            csvWriter.writeNext(payslipRecord);

            // Close the CSVWriter to ensure all data is flushed and the file is closed properly
            csvWriter.close();

            System.out.println("Data appended successfully.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void createMultiplePayslips(ArrayList<Payslip> payslips) throws Exception {
        for (Payslip payslip: payslips) {
            int employeeNumber = payslip.getEmployeeNumber();
            String[] employeeData = new CSVEmployeeRepository().getEmployeeRecordByID(employeeNumber);
            System.out.println(employeeData.length);

            String[] payslipRecord = {
                    String.valueOf(payslip.getPayslipNumber()), // payslip number
                    String.valueOf(payslip.getEmployeeNumber()), // employee number
                    DateUtil.dateToString(payslip.getStartPayDate()), // start pay date
                    DateUtil.dateToString(payslip.getEndPayDate()), // end pay date
                    employeeData[11], // position
                    employeeData[13], // basic salary
                    employeeData[18], // hourly rate
                    String.valueOf(payslip.getTotalHoursWorked()),
                    String.valueOf(payslip.getGrossIncome()),
                    String.valueOf(payslip.getRiceSubsidy()),
                    String.valueOf(payslip.getPhoneAllowance()),
                    String.valueOf(payslip.getClothingAllowance()),
                    String.valueOf(payslip.getDeductionSSS()),
                    String.valueOf(payslip.getDeductionPHILHEALTH()),
                    String.valueOf(payslip.getWithheldTax()),
            };


            try {
                // Create a FileWriter object with append mode
                FileWriter fileWriter = new FileWriter(CSVFileNames.PAYSLIP_PATH, true);

                // Create a CSVWriter object with default separator and quote character
                CSVWriter csvWriter = new CSVWriter(fileWriter);

                // Write the new data to the CSV file
                csvWriter.writeNext(payslipRecord);

                // Close the CSVWriter to ensure all data is flushed and the file is closed properly
                csvWriter.close();

                System.out.println("Data appended successfully.");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void modifyPayslip(int payslipNumber, Payslip payslip) throws Exception {
        // List of payslip records.
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.PAYSLIP_PATH));
        list.remove(0); // remove header

        for (String[] rowData : list) {
            int csvPayslipNumber = Integer.parseInt(rowData[0]);

            if (payslipNumber == csvPayslipNumber) {
                int employeeNumber = payslip.getEmployeeNumber();
                Date startPayPeriod = payslip.getStartPayDate();
                Date endPayPeriod = payslip.getEndPayDate();

                String[] employeeData = new CSVEmployeeRepository().getEmployeeRecordByID(employeeNumber);
                int basicSalary = Integer.parseInt(employeeData[13].replace(",", ""));
                float hourlyRate = Float.parseFloat((employeeData[18].replace(",", "")));
                ArrayList<Timesheet> timesheets = new CSVTimesheetRepository().getInvolvedTimesheets(
                        payslip.getEmployeeNumber(),
                        startPayPeriod,
                        endPayPeriod
                );
                GrossSalary grossSalary = new GrossSalary(
                        startPayPeriod,
                        endPayPeriod,
                        hourlyRate,
                        timesheets
                );
                Allowance allowance = new Allowance(
                        payslip.getRiceSubsidy(),
                        payslip.getClothingAllowance(),
                        payslip.getPhoneAllowance()
                );
                Deduction deduction = new Deduction(basicSalary, grossSalary.calculateSalary());
                NetSalary netSalary = new NetSalary(startPayPeriod, endPayPeriod, hourlyRate, timesheets, deduction);

                String[] payslipRecord = {
                        String.valueOf(payslip.getPayslipNumber()), // payslip number
                        String.valueOf(payslip.getEmployeeNumber()), // employee number
                        DateUtil.dateToString(payslip.getStartPayDate()), // start pay date
                        DateUtil.dateToString(payslip.getEndPayDate()), // end pay date
                        employeeData[11], // position
                        employeeData[13], // basic salary
                        employeeData[18], // hourly rate
                        String.valueOf(payslip.getGrossIncome()),
                        String.valueOf(payslip.getRiceSubsidy()),
                        String.valueOf(payslip.getPhoneAllowance()),
                        String.valueOf(payslip.getClothingAllowance()),
                        String.valueOf(payslip.getDeductionSSS()),
                        String.valueOf(payslip.getDeductionPHILHEALTH()),
                        String.valueOf(payslip.getWithheldTax()),
                };

                saveModifiedPayslip(payslipNumber, payslipRecord);
            }
        }
    }

    public void saveModifiedPayslip(int payslipNumber, String[] updatedPayslip) throws Exception {
        List<String[]> records = CSVUtil.readAllLines(Path.of(CSVFileNames.PAYSLIP_PATH));
        records.remove(0); // Remove the header row

        for (String[] arrPayslip : records) {
            if (payslipNumber == Integer.parseInt(arrPayslip[0])) {
                // Update the fields of the found record with the new employee data
                System.arraycopy(updatedPayslip, 0, arrPayslip, 0, updatedPayslip.length);
                break; // Exit the loop once the record is updated
            }
            System.out.println(arrPayslip.toString());
        }

        // Write the updated records back to the CSV file
        try (CSVWriter writer = new CSVWriter(new FileWriter(CSVFileNames.PAYSLIP_PATH))) {
            // Write the header row first
            writer.writeNext(new String[]{
                    "PAYSLIP_NO.",
                    "EMPLOYEE_NO.",
                    "PERIOD_START_DATE",
                    "PERIOD_END_DATE",
                    "EMPLOYEE POSITION",
                    "MONTHLY_RATE", "HOURLY_RATE", "TOTAL_HOURS_WORKED",
                    "GROSS_INCOME",
                    "Rice Subsidy",
                    "Phone Allowance",
                    "Clothing Allowance",
                    "Social Security System",
                    "Philhealth",
                    "Pag-Ibig",
                    "Withholding Tax"
            });
            // Write each updated record
            for (String[] record : records) {
                writer.writeNext(record);
            }
        }
    }

    @Override
    public void deletePayslip(int payslipNumber) throws Exception {
        List<String[]> allElements = CSVUtil.readAllLines(Path.of(CSVFileNames.PAYSLIP_PATH));
        allElements.remove(getPayslipRowNumber(payslipNumber));
        FileWriter sw = new FileWriter(CSVFileNames.PAYSLIP_PATH);
        CSVWriter writer = new CSVWriter(sw);

        writer.writeAll(allElements);
        writer.close();
    }

    private int getPayslipRowNumber(int payslipNumber) throws Exception {
        int counter = 0;
        List<String[]> payslips = CSVUtil.readAllLines(Path.of(CSVFileNames.PAYSLIP_PATH));
        payslips.remove(0); //remove headers

        for (String[] payslip: payslips) {
            counter++;
            if (payslipNumber == Integer.valueOf(payslip[0])) {
                break;
            }
        }
        return counter;
    }
}