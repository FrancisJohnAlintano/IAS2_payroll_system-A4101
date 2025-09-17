package employee;

import com.example.payrollsystem.repository.CSVEmployeeRepository;

public class deleteEmployeeTest {
    public static void main(String[] args) throws Exception {
        new CSVEmployeeRepository().deleteEmployee(10017);
    }
}
