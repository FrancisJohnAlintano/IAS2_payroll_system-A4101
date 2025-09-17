package payslip;

import com.example.payrollsystem.repository.CSVPayslipRepository;
import com.example.payrollsystem.repository.CSVTimesheetRepository;

public class TestGetPayslipByPaslipNumber {
    public static void main(String[] args) throws Exception {
        System.out.println(new CSVPayslipRepository().getPayslipByPayslipNumber(1));;
    }
}
