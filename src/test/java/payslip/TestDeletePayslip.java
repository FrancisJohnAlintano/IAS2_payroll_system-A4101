package payslip;

import com.example.payrollsystem.repository.CSVPayslipRepository;

public class TestDeletePayslip {
    public static void main(String[] args) throws Exception {
        new CSVPayslipRepository().deletePayslip(50);
    }
}
