package com.example.payrollsystem.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Deduction {
    /**
     * Accurate deduction computation requires both the employee's basic salary and gross salary.
     */
    private double basicSalary;
    private double grossSalary;
    private double philhealth;
    private double sss;
    private double pagibig;
    private double taxable_income;
    private double witholding_tax;


    public Deduction(double monthlyRate, double grossSalary) {
        this.basicSalary = monthlyRate;
        this.grossSalary = grossSalary;
        this.pagibig = deductPagIbig();
        this.philhealth = deductPhilHealth();
        this.sss = deductSSS();
        this.taxable_income = getTaxableIncome();
        this.witholding_tax = getWithholdingTax();
    }

    public double deductPhilHealth() {
        double premium_rate = 0.03f, employee_share = 2;
        if (basicSalary <= 10_000)
            return 300 / employee_share;
        else if (basicSalary > 10_000 && basicSalary < 60_000)
            return (basicSalary * premium_rate) / employee_share;
        else
            return 1_800 / employee_share;
    }

    public double deductPagIbig() {
        double contribution = basicSalary >= 1_500 ? basicSalary * 0.02f
                : (basicSalary >= 1_000) ? basicSalary * 0.01f
                : 0.00f;

        return (contribution >= 100) ? 100 : contribution;
    }

    public double deductSSS() {
        if (grossSalary < 3_250)
            return 135.00f;

        else if (grossSalary >= 24_750)
            return 1_125.00f;

        else {
            int minimum_salary_limit = 3_250,
                    maximum_salary_limit = 3_750;
            float contribution = 157.50f;
            while (contribution < 1125) {
                if (grossSalary >= minimum_salary_limit && grossSalary < maximum_salary_limit) {
                    return contribution;
                } else {
                    minimum_salary_limit += 500;
                    maximum_salary_limit += 500;
                    contribution += 22.50f;
                }
            }
            return 0.00d;
        }
    }

    public double totalContribution() {
        return deductPagIbig() + deductSSS() + deductPhilHealth();
    }

    public double getTotalDeduction() {
        return totalContribution() + getWithholdingTax();
    }


    public double getTaxableIncome() {
        return grossSalary - totalContribution();
    }

    public double getWithholdingTax() {
        double taxable_income = grossSalary - totalContribution();

        if (taxable_income <= 20_832)
            return 0;
        else if (taxable_income < 33_333)
            return (taxable_income - 20_833) * 0.2d;
        else if (taxable_income < 66_667)
            return ((taxable_income - 33_333) * 0.25d) + 2_500;
        else if (taxable_income < 166_667)
            return ((taxable_income - 66_667) * 0.3d) + 10_833;
        else if (taxable_income < 666_667)
            return ((taxable_income - 166_667) * 0.32d) + 40_833.33f;
        else
            return ((taxable_income - 666_667) * 0.35d) + 200_833.33f;
    }
}
