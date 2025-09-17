package com.example.payrollsystem.model;

import com.example.payrollsystem.repository.CSVEmployeeRepository;
import com.example.payrollsystem.repository.CSVTimesheetRepository;
import lombok.Getter;
import lombok.Setter;

import java.text.ParseException;
import java.util.Date;

@Getter
@Setter
public class Payslip {
    // Payslip description attributes
    private int payslipNumber;
    private int employeeNumber;
    private String employeeFullName;
    private Date startPayDate;
    private Date endPayDate;
    private String position;
    // Earnings
    private float hourlyRate;
    private double totalHoursWorked;
    private double grossIncome;
    // Benefits
    private int riceSubsidy;
    private int phoneAllowance;
    private int clothingAllowance;
    private double totalBenefits;
    // Deductions including Contributions & Tax
    private double deductionSSS;
    private double deductionPHILHEALTH;
    private double deductionPAGIBIG;
    private double withheldTax;
    private double takeHomePay;

    // Constructor without takeHomePay parameter
    public Payslip(int payslipNumber, int employeeNumber, GrossSalary grossSalary, NetSalary netSalary, Allowance allowance) throws Exception {
        this.payslipNumber = payslipNumber;
        this.startPayDate = grossSalary.getStartPayPeriod();
        this.endPayDate = grossSalary.getEndPayPeriod();
        this.grossIncome = grossSalary.calculateSalary();
        this.riceSubsidy = allowance.getRiceSubsidy();
        this.phoneAllowance = allowance.getPhoneAllowance();
        this.clothingAllowance = allowance.getClothingAllowance();
        this.totalBenefits = riceSubsidy + phoneAllowance + clothingAllowance;
        this.deductionSSS = netSalary.getDeduction().getSss();
        this.deductionPHILHEALTH = netSalary.getDeduction().getPhilhealth();
        this.deductionPAGIBIG = netSalary.getDeduction().getPagibig();
        this.withheldTax = netSalary.getDeduction().getWithholdingTax();
        this.takeHomePay = netSalary.calculateSalary();
        this.totalHoursWorked = grossSalary.getTimesheetsTotalHoursWorked();
        this.hourlyRate = grossSalary.getHourlyRate();
        String[] employee = new CSVEmployeeRepository().getEmployeeRecordByID(employeeNumber);
        this.position = employee[11];
        this.hourlyRate = Float.valueOf(employee[18]);
        this.employeeNumber = employeeNumber;
        this.employeeFullName = employee[1] + ", " + employee[2];
    }

    public void displayEmployeePayslip() throws ParseException {
        System.out.println("PAYSLIP NO." + getPayslipNumber());
        System.out.println("PERIOD START DATE " + startPayDate.toString());
        System.out.println("PERIOD END   DATE " + endPayDate.toString());
        System.out.println("HOURLY RATE      " + hourlyRate);
        System.out.println("GROSS INCOME     " + grossIncome);

        System.out.println("RICE Subsidy     " + riceSubsidy);
        System.out.println("Clothing Allowance     " + clothingAllowance);
        System.out.println("Phone Allowance     " + phoneAllowance);
        System.out.println("TOTAL BENEFITS      " + totalBenefits);

        System.out.println("SSS                 " + deductionSSS);
        System.out.println("PHILHEALTH          " + deductionPHILHEALTH);
        System.out.println("PAGIBIG             " + deductionPAGIBIG);

        System.out.println("TAKE HOME PAY       " + takeHomePay);

    }
}
