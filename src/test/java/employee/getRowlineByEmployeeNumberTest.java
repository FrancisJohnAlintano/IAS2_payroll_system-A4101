package employee;

import com.example.payrollsystem.repository.CSVEmployeeRepository;

public class getRowlineByEmployeeNumberTest {
    public static void main(String[] args) throws Exception {
        System.out.println(new CSVEmployeeRepository().getEmployeeNumberRowline(10001));
    }
}
