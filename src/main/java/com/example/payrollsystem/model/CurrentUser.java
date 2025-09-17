package com.example.payrollsystem.model;

/**
 * Utility class for caching and managing the current login user's employee number.
 */
public class CurrentUser {
    private static int employeeNumber;

    /**
     * Retrieves the employee number of the current logged-in user.
     * @return The employee number.
     */
    public static int getEmployeeNumber() {
        return employeeNumber;
    }

    /**
     * Sets the employee number of the current logged-in user.
     * @param employeeNumber The employee number to set.
     */
    public static void setEmployeeNumber(int employeeNumber) {
        CurrentUser.employeeNumber = employeeNumber;
    }
}
