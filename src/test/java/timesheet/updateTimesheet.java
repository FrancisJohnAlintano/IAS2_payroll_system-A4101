package timesheet;

import com.example.payrollsystem.repository.CSVTimesheetRepository;

import java.util.Date;

public class updateTimesheet {
    public static void main(String[] args) throws Exception {
        new CSVTimesheetRepository().modifyTimesheet(10,new Date(),new String[] {
                "10","Alvaro","Roderick","02/22/2024","19:51","20:00"
        });
    }
}
