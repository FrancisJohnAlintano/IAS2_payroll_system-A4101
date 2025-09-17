package timesheet;

import com.example.payrollsystem.repository.CSVTimesheetRepository;
import com.example.payrollsystem.util.DateUtil;

import java.text.ParseException;

public class TestModifyTimesheet {
    public static void main(String[] args) throws Exception {
        new CSVTimesheetRepository().modifyTimesheet(
                10_001, DateUtil.stringToDate("1/9/2022"),
                new String[] {
                        "10001","Crisostomo","Jose","1/9/2022","8:32","17:00"
                }
        );
    }
}
