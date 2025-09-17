package employee;

import com.example.payrollsystem.repository.CSVEmployeeRepository;

public class TestEmployeeRecordByID {
    public static void main(String[] args) throws Exception {
        System.out.println(new CSVEmployeeRepository().getEmployeeRecordByID(10_001)[18]);
    }
}
