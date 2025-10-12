package com.example.payrollsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseRoleInit {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:users.db"; // This will create users.db in project root
        Connection conn = null;

//        String sql = "CREATE TABLE IF NOT EXISTS roles ("
//                + "EmployeeID INTEGER PRIMARY KEY,"
//                + "role TEXT NOT NULL"
//                + ");";
//
//        try (Connection conn = DriverManager.getConnection(url);
//             Statement stmt = conn.createStatement()) {
//
//            stmt.execute(sql);
//            System.out.println("✅ Users table created (or already exists).");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

//        try{
//
//            conn = DriverManager.getConnection(url);
//
//            if (conn != null) {
//                System.out.println("Connected to SQLite users database.");
//
//                // Start Transaction
//                conn.setAutoCommit(false);
//
//                // Old and new column name and table name
//                String oldTable = "roles";
//                String newTable = "roles_temp";
//
//                // Step 1
//                String createNewTableSQL = "CREATE TABLE " + newTable + " AS SELECT EmployeeID, roles AS role FROM " + oldTable + ";";
//                try (Statement stmt = conn.createStatement()) {
//                    stmt.executeUpdate(createNewTableSQL);
//                    System.out.println("New table created");
//                }
//
//                // Step 2
//                String copyDataSQL = "INSERT INTO " + newTable + " SELECT * FROM " + oldTable + ";";
//                try (Statement stmt = conn.createStatement()) {
//                    stmt.executeUpdate(copyDataSQL);
//                    System.out.println("Data copied from old table to new table.");
//                }
//
//                // Step 3
//                String dropTableSQL = "DROP TABLE " + oldTable + ";";
//                try (Statement stmt = conn.createStatement()) {
//                    stmt.executeUpdate(dropTableSQL);
//                    System.out.println("Drop old table.");
//                }
//
//                // Step 4
//                String renameTableSQL = "ALTER TABLE " + newTable + " RENAME TO " + oldTable + ";";
//                try (Statement stmt = conn.createStatement()) {
//                    stmt.executeUpdate(renameTableSQL);
//                    System.out.println("New table renamed to old table name.");
//                }
//
//                // Commit the transaction
//                conn.commit();
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            try {
//                if (conn != null) {
//                    conn.rollback();
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//
//        } finally {
//            try {
//                if (conn != null) {
//                    conn.close();
//                }
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }

    }
}
