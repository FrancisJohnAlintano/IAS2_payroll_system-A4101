package com.example.payrollsystem.repository;

import com.example.payrollsystem.model.Allowance;
import com.example.payrollsystem.model.Employee;

import java.io.IOException;
import java.util.ArrayList;

public interface EmployeeRepository {

    int getEmployeeNumberRowline(int employeeNumber) throws Exception;

    void createEmployee(Employee employee, Allowance allowance) throws RuntimeException, IOException;

    void createMultipleEmployee(ArrayList<Employee> employees);

    String[] getEmployeeRecordByID(int employeeID) throws Exception;

    String[] getEmployeeRecord(String[] employeeDetails);

    Employee getEmployeeRecord(Employee employee);

    boolean isEmployeeExist(String employeeNumber);

    void updateEmployee(int rowLine, String[] Employee) throws Exception;

    void updateEmployeeByID(int employeeID, String[] Employee);

    void deleteEmployee(int employeeRowDelete) throws Exception;


    void deleteMultipleEmployee(ArrayList<Integer> rowsToDelete);

    void clearAllEmployees();
}
