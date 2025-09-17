package payslip;

import com.example.payrollsystem.model.*;
import com.example.payrollsystem.repository.CSVPayslipRepository;
import com.example.payrollsystem.repository.CSVTimesheetRepository;

import java.util.Date;

public class TestModifyPayslip {
    public static void main(String[] args) throws Exception {
        Date startPayPeriod = new Date();
        startPayPeriod.setYear(122);
        startPayPeriod.setMonth(1);
        startPayPeriod.setDate(1);


        Date endPayPeriod = new Date();
        endPayPeriod.setYear(122);
        endPayPeriod.setMonth(1);
        endPayPeriod.setDate(31);


        GrossSalary grossSalary = new GrossSalary(startPayPeriod, endPayPeriod, 373.04f,
                new CSVTimesheetRepository().getInvolvedTimesheets(10_001, startPayPeriod, endPayPeriod));

        System.out.println("WAIT MY TIMESHEETS RECORD Size = " + grossSalary.getTimesheetsRecord().size());

        Deduction deduction = new Deduction(62670,grossSalary.calculateSalary());

        NetSalary netSalary = new NetSalary(startPayPeriod,endPayPeriod, grossSalary.getHourlyRate(),new CSVTimesheetRepository().getInvolvedTimesheets(CurrentUser.getEmployeeNumber(),startPayPeriod,endPayPeriod),deduction);

        Allowance allowance = new Allowance(1_000,2_000, 1_500);

        Payslip payslip = new Payslip(1,10_001,grossSalary,netSalary,allowance);

        payslip.displayEmployeePayslip();

        new CSVPayslipRepository().modifyPayslip(payslip.getPayslipNumber(), payslip);
    }
}
