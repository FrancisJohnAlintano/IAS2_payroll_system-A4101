package leaverequest;

import com.example.payrollsystem.model.LeaveRequest;
import com.example.payrollsystem.repository.CSVLeaveRequestRepository;

public class TestUpdateLeaveRequestToApproved {
    public static void main(String[] args) throws Exception {
        new CSVLeaveRequestRepository().updateLeaveRequest(
                3L,
                new String[] {
                        "3","10001","Crisostomo","Jose","EMERGENCY","02/24/2024","03/18/2024","03/23/2024","APPROVED"
                }
        );
    }
}
