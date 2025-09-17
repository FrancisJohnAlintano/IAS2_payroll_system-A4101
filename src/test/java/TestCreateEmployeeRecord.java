import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.Allowance;
import com.example.payrollsystem.model.Employee;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.repository.CSVEmployeeRepository;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Calendar;
import java.util.Date;

public class TestCreateEmployeeRecord {
    public static void main(String[] args) throws Exception {

        int currentYear = Calendar.getInstance().get(Calendar.YEAR);


        Employee employee = new Employee(
                10026,
                "Jomari",
                "Abejo",
                        "November 28, 1990",
                "Universe",
                "1234",
                "1234",
                "1234",
                "1234",
                "1234",
                "Probationary",
                "Hmmm",
                "Rodz",
                10_000,
                5_000,
                150f
        );
        Allowance allowance = new Allowance(1_500,1_000,1_000);

        new CSVEmployeeRepository().createEmployee(employee,allowance);

        CSVUtil.readAllLines(Path.of(CSVFileNames.EMPLOYEE_DATA));
    }
}
