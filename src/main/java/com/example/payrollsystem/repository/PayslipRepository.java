package com.example.payrollsystem.repository;

import com.example.payrollsystem.model.Payslip;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;

public interface PayslipRepository {
    int generatePayslipNumber() throws IOException, CsvValidationException;
    Payslip getPayslipByPayslipNumber(int payslipNumber) throws Exception;
    void createPayslip(Payslip payslip) throws Exception;

    void createMultiplePayslips(ArrayList<Payslip> payslips) throws Exception;
    void modifyPayslip(int payslipNumber, Payslip payslip) throws Exception;
    void deletePayslip(int payslipNumber) throws Exception;

}
