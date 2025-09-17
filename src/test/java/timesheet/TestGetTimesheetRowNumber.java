package timesheet;

import com.example.payrollsystem.repository.CSVTimesheetRepository;
import com.example.payrollsystem.util.DateUtil;

import java.text.ParseException;

public class TestGetTimesheetRowNumber
{
    public static void main(String[] args) throws Exception {
        System.out.println(new CSVTimesheetRepository().getTimesheetRowNumber(10_018, DateUtil.stringToDate("09/13/2022")));
    }
}
