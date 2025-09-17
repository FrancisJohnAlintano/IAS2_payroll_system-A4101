package timesheet;

import com.example.payrollsystem.model.Timesheet;
import com.example.payrollsystem.repository.CSVTimesheetRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class createTimesheetTest {
    public static void main(String[] args) {
        Timesheet timesheet = new Timesheet(10,"Alvaro", "Roderick", new Date(),"08:00","17:00");
        new CSVTimesheetRepository().createTimesheet(timesheet);
    }
}
