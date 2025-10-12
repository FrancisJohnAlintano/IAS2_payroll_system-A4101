module com.example.payrollsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.opencsv;
    requires lombok;
    requires java.sql;
    requires jbcrypt;

    exports com.example.payrollsystem.model;
    opens com.example.payrollsystem to javafx.fxml;
    exports com.example.payrollsystem;
    opens com.example.payrollsystem.controller to javafx.fxml;
    exports com.example.payrollsystem.controller;
    exports com.example.payrollsystem.controller.employee;
    opens com.example.payrollsystem.controller.hr;
    exports com.example.payrollsystem.controller.hr;
    opens com.example.payrollsystem.controller.employee;
    exports com.example.payrollsystem.controller.payroll;
    opens com.example.payrollsystem.controller.payroll;
}