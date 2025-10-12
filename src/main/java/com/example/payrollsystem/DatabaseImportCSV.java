package com.example.payrollsystem;

import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;

public class DatabaseImportCSV {
    public static void main(String[] args) {

//        String dbUrl = "jdbc:sqlite:users.db";
//
//        try (Connection conn = DriverManager.getConnection(dbUrl);) {
//
//            String insertSQL = "INSERT OR REPLACE INTO users(EmployeeID, username, password) VALUES(?, ?, ?)";
//
//            String empID = "";
//            String username = "";
//            String password = "";
//            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
//
//            PreparedStatement pstmt = conn.prepareStatement(insertSQL);
//
//            pstmt.setString(1, empID);
//            pstmt.setString(2, username);
//            pstmt.setString(3, hashedPassword);
//            pstmt.executeUpdate();
//
//            System.out.println("User added successfully.");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        String dbUrl = "jdbc:sqlite:users.db";

        try (Connection conn = DriverManager.getConnection(dbUrl);) {

            String insertSQL = "INSERT OR REPLACE INTO roles(EmployeeID, role) VALUES(?, ?)";

            String empID = "10004";
            String role = "Payroll Manager";

            PreparedStatement pstmt = conn.prepareStatement(insertSQL);

            pstmt.setString(1, empID);
            pstmt.setString(2, role);
            pstmt.executeUpdate();

            System.out.println("Role added successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }









    }
}
