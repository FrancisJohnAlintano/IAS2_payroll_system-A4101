import com.example.payrollsystem.controller.LoginController;
//import com.motorph.models.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

public class TestRoleBasedAccessControl {
    private LoginController loginController;

    @BeforeEach
    void setup() {
        loginController = new LoginController();
    }

    @DisplayName("HR Admin should have full access to HR module.")
    @Test
    void testHRAdminCanAccessHRModule() throws SQLException {
        boolean result = loginController.verifyUser("imJose", "password123");
        boolean canAccess = loginController.hasHRAdministratorRole(loginController.EmployeeID);
        Assertions.assertTrue(canAccess, "HR Admin should have full access to HR module.");
    }

    @DisplayName("Payroll Admin should have full access to Payroll module.")
    @Test
    void testPayrollAdminHasFullAccess() throws SQLException {
        boolean result = loginController.verifyUser("imAnthony", "P$5bJk#9Fz!");
        boolean canAccess = loginController.hasPayrollAdministratorRole(loginController.EmployeeID);
        Assertions.assertTrue(canAccess, "Payroll Admin should have full access to Payroll module.");
    }

}
