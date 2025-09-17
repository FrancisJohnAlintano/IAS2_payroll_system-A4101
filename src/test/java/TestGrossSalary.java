import com.example.payrollsystem.model.GrossSalary;
import com.example.payrollsystem.repository.CSVTimesheetRepository;

import java.util.Date;

public class TestGrossSalary {
    public static void main(String[] args) throws Exception {
        Date startPayPeriod = new Date();
        startPayPeriod.setYear(122);
        startPayPeriod.setMonth(0);
        startPayPeriod.setDate(1);

        Date endPayPeriod = new Date();
        endPayPeriod.setYear(122);
        endPayPeriod.setMonth(0);
        endPayPeriod.setDate(31);
        System.out.println(endPayPeriod.toString());

        GrossSalary grossSalary = new GrossSalary(startPayPeriod, endPayPeriod, 150f,
                new CSVTimesheetRepository().getInvolvedTimesheets(10_001, startPayPeriod, endPayPeriod));

        System.out.println(grossSalary.getTimesheetsRecord().size());
        System.out.println(grossSalary.calculateSalary());
    }
}
