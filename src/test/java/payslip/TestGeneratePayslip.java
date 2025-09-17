package payslip;

import com.example.payrollsystem.repository.CSVPayslipRepository;
import com.opencsv.exceptions.CsvValidationException;

import java.io.IOException;

public class TestGeneratePayslip {
    public static void main(String[] args) throws CsvValidationException, IOException {
        System.out.println(new CSVPayslipRepository().generatePayslipNumber());
    }
}
