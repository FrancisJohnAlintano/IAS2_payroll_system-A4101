package com.example.payrollsystem.controller.payroll;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.*;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.repository.CSVTimesheetRepository;
import com.example.payrollsystem.util.DateUtil;
import com.example.payrollsystem.util.DecimalFormatter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import lombok.SneakyThrows;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class PayrollPayslipController implements Initializable {

    @FXML
    private TableView<Payslip> payslipTableView;

    @FXML
    private TableColumn<Integer, Payslip> tc_employeeNumber;

    @FXML
    private TableColumn<Date, Payslip> tc_endPayDate;

    @FXML
    private TableColumn<Date, Payslip> tc_grossIncome;

    @FXML
    private TableColumn<Integer, Payslip> tc_payslipNumber;

    @FXML
    private TableColumn<Date, Payslip> tc_startPayDate;

    @FXML
    private TableColumn<Integer, Payslip> tc_takeHomePay;

    @FXML
    private TableColumn<Integer, Payslip> tc_totalBenefits;

    @FXML
    private TableColumn<Integer, Payslip> tc_totalHoursWorked;

    @FXML
    void employeesPayslipClicked(ActionEvent event) {

    }

    @FXML
    void generatePayslip(ActionEvent event) throws IOException {
        SceneController.generateEmployeePayslip(event);
    }

    @FXML
    void logoutClicked(ActionEvent event) throws IOException {
        SceneController.loginScene(event);
    }

    @FXML
    void monthlySummaryReportClicked(ActionEvent event) {
        System.out.println("In progress");
    }

    @FXML
    void viewPayslip(ActionEvent event) {
        try {
            Payslip payslip = payslipTableView.getSelectionModel().getSelectedItem();
            payslip.displayEmployeePayslip();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Payslip Record");
            alert.setHeaderText("MotorPH\n7 Jupiter Avenue cor. F. Sandoval Jr., Bagong Nayon, Quezon City\nPhone: (028) 911-5071 / (028) 911-5072 / (028) 911-5073\nEmail: corporate@motorph.com\n");
            alert.setContentText("" +
                    "Payslip #. : " + payslip.getPayslipNumber() + "\n" +
                    "Employee # : " + payslip.getEmployeeNumber() + "\n" +
                    "Employee Name : " + payslip.getEmployeeFullName() + "\n" +
                    "Period Start Pay Date : " + DateUtil.dateToString(payslip.getStartPayDate()) + "\n" +
                    "Period End Pay Date : " + DateUtil.dateToString(payslip.getEndPayDate()) + "\n" +
                    "Position: " + payslip.getPosition() + "\n" +
                    "\nEarnings \n" +
                    "Hourly Rate: " + "₱"+ DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getHourlyRate())) + "\n" +
                    "Total Hours Worked: " + DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getTotalHoursWorked())) + "\n" +
                    "Gross Income: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getGrossIncome())) + "\n" +
                    "\nBenefits \n" +
                    "Rice Subsidy: ₱" + payslip.getRiceSubsidy() + "\n" +
                    "Clothing Allowance: ₱" + payslip.getClothingAllowance() + "\n" +
                    "Phone Allowance: ₱" + payslip.getPhoneAllowance() + "\n" +
                    "Total Benefits: ₱" + payslip.getTotalBenefits() + "\n" +
                    "\nDeduction\n"+
                    "Sss: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getDeductionSSS())) + "\n" +
                    "Philhealth: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getDeductionPHILHEALTH())) + "\n" +
                    "Pagibig: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getDeductionPAGIBIG())) + "\n" +
                    "Withheld Tax: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getWithheldTax())) + "\n" +
                    "Total Deduction: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf((
                    payslip.getDeductionSSS()+
                            payslip.getDeductionPHILHEALTH()+
                            payslip.getDeductionPAGIBIG()+
                            payslip.getWithheldTax()))) + "\n" +
                    "\nTake Home Pay: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getTakeHomePay())));

            alert.showAndWait();
        }
        catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Payslip Error");
            alert.setContentText("Before selecting \"view payslip,\" please choose the payslip row.");
            alert.showAndWait();
        }
    }

    @SneakyThrows
    @Override
    public void initialize(URL location, ResourceBundle resources) {

        List<String[]> payslips = CSVUtil.readAllLines(Path.of(CSVFileNames.PAYSLIP_PATH));
        payslips.remove(0); // remove headers

        // Get current Employee data


        ArrayList<Payslip> processedPayslips = new ArrayList<>();

        for (String[] csvPayslip : payslips) {
            Allowance allowance = new Allowance(Integer.parseInt(String.valueOf(csvPayslip[10]).replace(",", "")), Integer.parseInt(csvPayslip[11].replace(",", "")), Integer.valueOf(csvPayslip[9].replace(",", "")));

            GrossSalary grossSalary = new GrossSalary(
                    DateUtil.stringToDate(csvPayslip[2]),
                    DateUtil.stringToDate(csvPayslip[3]),
                    Float.valueOf(csvPayslip[6]),
                    new CSVTimesheetRepository().getInvolvedTimesheets(
                            Integer.parseInt(csvPayslip[1]),
                            DateUtil.stringToDate(csvPayslip[2]),
                            DateUtil.stringToDate(csvPayslip[3])));

            Deduction deduction = new Deduction(Double.parseDouble(csvPayslip[6]), grossSalary.calculateSalary());

            NetSalary netSalary = new NetSalary(
                    DateUtil.stringToDate(csvPayslip[2]),
                    DateUtil.stringToDate(csvPayslip[3]),
                    Float.valueOf(csvPayslip[6]),
                    new CSVTimesheetRepository().getInvolvedTimesheets(
                            Integer.parseInt(csvPayslip[1]),
                            DateUtil.stringToDate(csvPayslip[2]),
                            DateUtil.stringToDate(csvPayslip[3])
                    ), deduction);

            Payslip payslip = new Payslip(Integer.parseInt(csvPayslip[0]), Integer.parseInt(csvPayslip[1]), grossSalary, netSalary, allowance);
            if (payslip.getGrossIncome() <= 1.00) {
                payslip.setTotalBenefits(0);
                payslip.setTakeHomePay(0);
            }

            processedPayslips.add(payslip);
        }

        ObservableList<Payslip> list = FXCollections.observableArrayList(processedPayslips);

        payslipTableView.setItems(list);
    }
}
