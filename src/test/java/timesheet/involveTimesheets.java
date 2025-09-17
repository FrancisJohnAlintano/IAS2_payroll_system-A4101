package timesheet;

import com.example.payrollsystem.model.CurrentUser;
import com.example.payrollsystem.model.Timesheet;
import com.example.payrollsystem.repository.CSVTimesheetRepository;

import java.util.ArrayList;
import java.util.Date;

public class involveTimesheets {
    public static void main(String[] args) throws Exception {

        Date startPayPeriod = new Date();
        startPayPeriod.setYear(122);
        startPayPeriod.setMonth(0);
        startPayPeriod.setDate(1);

        Date endPayPeriod = new Date();
        endPayPeriod.setYear(122);
        endPayPeriod.setMonth(0);
        endPayPeriod.setDate(31);

        CurrentUser.setEmployeeNumber(10_001);
        ArrayList<Timesheet> timesheets = new CSVTimesheetRepository().getInvolvedTimesheets(CurrentUser.getEmployeeNumber(),
                startPayPeriod,endPayPeriod);

        System.out.println(timesheets.size());
    }
}
