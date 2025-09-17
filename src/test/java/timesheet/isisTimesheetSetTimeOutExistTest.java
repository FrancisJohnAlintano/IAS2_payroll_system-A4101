package timesheet;

import com.example.payrollsystem.repository.CSVTimesheetRepository;

public class isisTimesheetSetTimeOutExistTest {
    public static void main(String[] args) throws Exception {
        System.out.println(new CSVTimesheetRepository().isTimesheetTimeOutZero(10,"02/22/2024"));
    }
}
