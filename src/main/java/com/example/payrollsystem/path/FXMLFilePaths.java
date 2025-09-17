package com.example.payrollsystem.path;

public class FXMLFilePaths {
    /**
     * All actors can access login view
     */
    public static final String LOGIN_VIEW_FXML = "src\\main\\resources\\com\\example\\payrollsystem\\Login.fxml";


    /**
     * This is the fxml paths for employee self-service portal ui or views.
     */
    public static final String BASE_PATH = "src\\main\\resources\\com\\example\\payrollsystem\\";
    public static final String PROFILE_VIEW_FXML = BASE_PATH + "employee\\Profile.fxml";
    public static final String TIMESHEET_VIEW_FXML = BASE_PATH + "employee\\Timesheet.fxml";
    public static final String LEAVE_REQUEST_FXML = BASE_PATH + "employee\\LeaveRequest.fxml";
    public static final String PAYSLIP_VIEW_FXML = BASE_PATH + "employee\\Payslip.fxml";
    public static final String SUBMIT_VIEW_FXML = BASE_PATH + "employee\\submitLeaveRequest.fxml";

    public static final String HR_EMPLOYEES_VIEW = BASE_PATH + "hr\\employees_view.fxml";
    public static final String HR_CREATE_EMPLOYEE_VIEW = BASE_PATH + "hr\\employee_crud\\createEmployeeRecord.fxml";
    public static final String HR_TIMESHEETS_VIEW = BASE_PATH + "hr\\HRTimesheets.fxml";
    public static final String HR_LEAVE_REQUEST_HANDLING_VIEW = BASE_PATH + "hr\\HRLeaveRequestsHandling.fxml";

    public static final String PAYROLL_EMPLOYEE_PAYSLIPS = BASE_PATH + "payroll\\Payslip.fxml";
    public static final String PAYROLL_GENERATE_PAYSLIPS = BASE_PATH + "payroll\\GeneratePayslip.fxml";
    public static final String PAYROLL_MONTHLY_REPORT = BASE_PATH + "payroll\\PayrollSummaryReport.fxml";

    
}
