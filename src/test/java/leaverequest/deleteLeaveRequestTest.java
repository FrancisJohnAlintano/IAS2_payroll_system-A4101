package leaverequest;

import com.example.payrollsystem.repository.CSVLeaveRequestRepository;

public class deleteLeaveRequestTest {
    public static void main(String[] args) throws Exception {
        new CSVLeaveRequestRepository().deleteLeaveRequest(2L);
    }
}
