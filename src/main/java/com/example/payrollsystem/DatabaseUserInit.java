package com.example.payrollsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseUserInit {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:users.db"; // This will create users.db in project root

        String sql = "CREATE TABLE IF NOT EXISTS users ("
                + "EmployeeID INTEGER PRIMARY KEY,"
                + "username TEXT NOT NULL,"
                + "password TEXT NOT NULL"
                + ");";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("✅ Users table created (or already exists).");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
