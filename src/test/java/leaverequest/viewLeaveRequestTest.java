package leaverequest;

import com.example.payrollsystem.repository.CSVLeaveRequestRepository;

import java.util.Arrays;

public class viewLeaveRequestTest {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(new CSVLeaveRequestRepository().viewLeaveRequest(1)));
    }
}
