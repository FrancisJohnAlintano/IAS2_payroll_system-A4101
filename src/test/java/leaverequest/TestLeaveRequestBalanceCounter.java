package leaverequest;

import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.LeaveRequest;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.services.LeaveRequestBalanceChecker;
import com.example.payrollsystem.util.DateUtil;
import com.example.payrollsystem.util.LeaveRequestParser;
import com.example.payrollsystem.util.LeaveRequestStatusParser;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TestLeaveRequestBalanceCounter {
    public static void main(String[] args) throws Exception {
        int CurrentUser = 10001; // jose crisostomo


        ArrayList<LeaveRequest> leaveRequests = new ArrayList<>();
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.LEAVE_PATH));
        list.remove(0); // remove headers
        for (String[] rowData : list) {
            if (Integer.parseInt(rowData[1]) == CurrentUser && DateUtil.getYear(DateUtil.stringToDate(rowData[5])).equals("2024")) {
                leaveRequests.add(new LeaveRequest(
                        Long.parseLong(rowData[0]),
                        Integer.parseInt(rowData[1]),
                        rowData[2],
                        rowData[3],
                        LeaveRequestParser.parseLeaveType(rowData[4]),
                        DateUtil.stringToDate(rowData[5]),
                        DateUtil.stringToDate(rowData[6]), DateUtil.stringToDate(rowData[7]), LeaveRequestStatusParser.parseLeaveType(rowData[8])
                ));
            }
        }


        LeaveRequestBalanceChecker leaveRequestBalanceChecker = new LeaveRequestBalanceChecker(leaveRequests);
        System.out.println(leaveRequestBalanceChecker.getEmergencyBalance());
        System.out.println(leaveRequestBalanceChecker.getSickBalance());
        System.out.println(leaveRequestBalanceChecker.getVacationBalance());
    }
}
