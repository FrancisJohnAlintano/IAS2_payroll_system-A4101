package com.example.payrollsystem.controller.employee;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.*;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.repository.CSVEmployeeRepository;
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
import javafx.scene.control.TextField;
import lombok.SneakyThrows;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class PayslipController implements Initializable {
    @FXML
    private TableView<Payslip> payslipTableView;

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
    private TextField tf_search;


    @FXML
    void viewPayslip(ActionEvent event) throws ParseException {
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
                    "Hourly Rate: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getHourlyRate())) + "\n" +
                    "Total Hours Worked: " + DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getTotalHoursWorked())) + "\n" +
                    "Gross Income: " + "₱"+DecimalFormatter.formatToTwoDecimals(Double.valueOf(payslip.getGrossIncome())) + "\n" +
                    "\nBenefits \n" +
                    "Rice Subsidy: " + payslip.getRiceSubsidy() + "\n" +
                    "Clothing Allowance: " + payslip.getClothingAllowance() + "\n" +
                    "Phone Allowance: " + payslip.getPhoneAllowance() + "\n" +
                    "Total Benefits: " + payslip.getTotalBenefits() + "\n" +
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

    @FXML
    void logoutClicked(ActionEvent event) throws IOException {
        SceneController.loginScene(event);
    }

    public void profileClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeeProfileScene(actionEvent);
    }

    public void timesheetClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeeTimesheetScene(actionEvent);
    }

    public void leaveRequestClicked(ActionEvent actionEvent) throws IOException {
        SceneController.leavesScene(actionEvent);
    }

    public void payslipClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeePayslipScene(actionEvent);
    }

    @SneakyThrows
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        List<String[]> payslips = CSVUtil.readAllLines(Path.of(CSVFileNames.PAYSLIP_PATH));
        payslips.remove(0); // remove headers

        // Get current Employee data
        String[] employee = new CSVEmployeeRepository().getEmployeeRecordByID(CurrentUser.getEmployeeNumber());
        Allowance allowance = new Allowance(Integer.valueOf(String.valueOf(employee[14]).replace(",","")), Integer.valueOf(employee[15].replace(",","")), Integer.valueOf(employee[16].replace(",","")));

        ArrayList<Payslip> processedPayslips = new ArrayList<>();

        for (String[] csvPayslip : payslips) {
            if (Integer.parseInt(csvPayslip[1]) == CurrentUser.getEmployeeNumber()) {
                GrossSalary grossSalary = new GrossSalary(
                        DateUtil.stringToDate(csvPayslip[2]),
                        DateUtil.stringToDate(csvPayslip[3]),
                        Float.valueOf(employee[18]),
                        new CSVTimesheetRepository().getInvolvedTimesheets(
                                CurrentUser.getEmployeeNumber(),
                                DateUtil.stringToDate(csvPayslip[2]),
                                DateUtil.stringToDate(csvPayslip[3])));

                Deduction deduction = new Deduction(Float.valueOf(employee[18]), grossSalary.calculateSalary());

                NetSalary netSalary = new NetSalary(
                        DateUtil.stringToDate(csvPayslip[2]),
                        DateUtil.stringToDate(csvPayslip[3]),
                        Float.valueOf(employee[18]),
                        new CSVTimesheetRepository().getInvolvedTimesheets(
                                CurrentUser.getEmployeeNumber(),
                                DateUtil.stringToDate(csvPayslip[2]),
                                DateUtil.stringToDate(csvPayslip[3])
                        ), deduction);
                Payslip payslip = new Payslip(Integer.valueOf(csvPayslip[0]),CurrentUser.getEmployeeNumber(), grossSalary, netSalary, allowance);

                processedPayslips.add(payslip);
            }
        }

        ObservableList<Payslip> list = FXCollections.observableArrayList(processedPayslips);

        payslipTableView.setItems(list);
    }
}
