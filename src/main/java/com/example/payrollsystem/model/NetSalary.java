package com.example.payrollsystem.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Date;

@Getter
public class NetSalary extends GrossSalary {
    private Deduction deduction;

    public NetSalary(Date startPayPeriod, Date endPayPeriod, Float hourlyRate, ArrayList<Timesheet> attendanceRecord, Deduction deduction) {
        super(startPayPeriod, endPayPeriod, hourlyRate, attendanceRecord);
        this.deduction = deduction;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() - deduction.getWithholdingTax() - deduction.totalContribution();
    }
}
