import com.example.payrollsystem.controller.LoginController;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

public class TestCredentialHandling {
    private LoginController loginController;

    @BeforeEach
    void setup() {
        loginController = new LoginController();
    }

    @DisplayName("Valid credentials should pass.")
    @Test
    void testValidLogin() throws SQLException {
        boolean result = loginController.verifyUser("imJose", "password123");
        Assertions.assertTrue(result, "Valid credentials should pass.");
    }

    @DisplayName("Invalid credentials should fail.")
    @Test
    void testInvalidPassword() throws SQLException {
        boolean result = loginController.verifyUser("imJose", "wrongpass");
        Assertions.assertFalse(result, "Invalid credentials should fail.");
    }

    // Testing ParameterizedQueries
    @DisplayName("SQL injection should be rejected.")
    @Test
    void testSQLInjectionAttempt() throws SQLException {
        boolean result = loginController.verifyUser("' OR 1=1;--", "anypass");
        Assertions.assertFalse(result, "SQL injection should be rejected.");
    }
}
