package leaverequest;

import com.example.payrollsystem.model.LeaveRequest;
import com.example.payrollsystem.model.LeaveRequestStatus;
import com.example.payrollsystem.model.LeaveType;
import com.example.payrollsystem.repository.CSVEmployeeRepository;
import com.example.payrollsystem.repository.CSVLeaveRequestRepository;
import com.example.payrollsystem.util.DateUtil;

import java.text.ParseException;
import java.util.Date;

public class createLeaveRequestTest {
    public static void main(String[] args) throws ParseException {
        new CSVLeaveRequestRepository().createLeaveRequest(new LeaveRequest(
                3L,
                10001,"Crisostomo","Jose", LeaveType.SICK,new Date(), DateUtil.stringToDate("02/24/2024"),DateUtil.stringToDate("02/29/2024"), LeaveRequestStatus.PENDING
        ));
    }
}
