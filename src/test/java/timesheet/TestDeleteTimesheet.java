package timesheet;

import com.example.payrollsystem.repository.CSVTimesheetRepository;
import com.example.payrollsystem.util.DateUtil;

import java.text.ParseException;

public class TestDeleteTimesheet {
    public static void main(String[] args) throws Exception {
        new CSVTimesheetRepository().deleteTimesheet(10_002, DateUtil.stringToDate("02/09/2022"));
    }
}
