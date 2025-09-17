package com.example.payrollsystem.controller.payroll;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.*;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.repository.CSVPayslipRepository;
import com.example.payrollsystem.repository.CSVTimesheetRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GeneratePayslipController {

    @FXML
    private Button btn_cancel;

    @FXML
    private Button btn_confirm;

    @FXML
    private DatePicker dp_endDate;

    @FXML
    private DatePicker dp_startDate;

    @FXML
    void cancelButtonClicked(ActionEvent event) throws IOException {
        SceneController.payrollEmployeePayslip(event);
    }

    @FXML
    void confirmBtnClicked(ActionEvent event) throws Exception {
        // Generate payslips for entire employees
        ArrayList<Payslip> payslips = new ArrayList<>();

        List<String[]> employeeList = CSVUtil.readAllLines(Path.of(CSVFileNames.EMPLOYEE_DATA));
        employeeList.remove(0); // remove headers

        int generatePayslipNumber = new CSVPayslipRepository().generatePayslipNumber();

        for (String[] employee: employeeList) {
            generatePayslipNumber++;
            LocalDate startDate = dp_startDate.getValue();
            LocalDate endDate = dp_endDate.getValue();

            Date startPayPeriod = Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
            Date endPayPeriod = Date.from(endDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

            GrossSalary grossSalary = new GrossSalary(startPayPeriod, endPayPeriod, Float.valueOf(employee[18]), new CSVTimesheetRepository().getInvolvedTimesheets(Integer.parseInt(employee[0]), startPayPeriod, endPayPeriod));

            Deduction deduction = new Deduction(Double.parseDouble(employee[13].replace(",","")),grossSalary.calculateSalary());

            NetSalary netSalary = new NetSalary(startPayPeriod,endPayPeriod, grossSalary.getHourlyRate(),new CSVTimesheetRepository().getInvolvedTimesheets(Integer.parseInt(employee[0]),startPayPeriod,endPayPeriod),deduction);

            Allowance allowance = new Allowance(Integer.parseInt(employee[14].replace(",","")),Integer.parseInt(employee[15].replace(",","")), Integer.parseInt(employee[16].replace(",","")));

            Payslip payslip = new Payslip(generatePayslipNumber,Integer.parseInt(employee[0]),grossSalary,netSalary,allowance);

            if (payslip.getGrossIncome() <= 1.00) {
                payslip.setTotalBenefits(0);
                payslip.setTakeHomePay(0);
            }
            payslips.add(payslip);
        }

        new CSVPayslipRepository().createMultiplePayslips(payslips);

        SceneController.payrollEmployeePayslip(event);
    }

    @FXML
    void periodEndDateModified(ActionEvent event) {

    }

    @FXML
    void periodStartDateModified(ActionEvent event) {

    }

}


