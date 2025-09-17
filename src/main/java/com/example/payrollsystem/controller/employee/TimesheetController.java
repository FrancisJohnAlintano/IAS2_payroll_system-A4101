package com.example.payrollsystem.controller.employee;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.CurrentUser;
import com.example.payrollsystem.model.Timesheet;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.repository.CSVEmployeeRepository;
import com.example.payrollsystem.repository.CSVTimesheetRepository;
import com.example.payrollsystem.util.DateUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class TimesheetController implements Initializable {

    @FXML
    private Button leaveRequestClicked;

    @FXML
    private Button payslipClicked;


    @FXML
    private Button profileClicked;

    @FXML
    private TableColumn<Timesheet, Integer> tc_employeeNumber;

    @FXML
    private TableColumn<Timesheet, String> tc_lastName;

    @FXML
    private TableColumn<Timesheet, String> tc_firstName;

    @FXML
    private TableColumn<Timesheet, String> tc_date;

    @FXML
    private TableColumn<Timesheet, String> tc_time_in;

    @FXML
    private TableColumn<Timesheet, String> tc_time_out;

    @FXML
    private TextField tf_search;

    @FXML
    private Button timesheetClicked;

    @FXML
    private TableView<Timesheet> tv_timesheets;

    @FXML
    private Label label_timesheetCount;

    @FXML
    void logoutClicked(ActionEvent event) throws IOException {
        SceneController.loginScene(event);
    }

    @FXML
    void searchClicked(ActionEvent event) throws Exception {
        String searchText = tf_search.getText().toLowerCase();

        // Clear data table view
        tv_timesheets.getItems().clear();

        // Add timesheets to arraylist
        ArrayList<Timesheet> timesheets = new ArrayList<>();
        // Remove the headers
        List<String[]> list = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
        list.remove(0);
        for (String[] item: list) {
            if(String.valueOf(CurrentUser.getEmployeeNumber()).equals(item[0]))
            timesheets.add(new Timesheet(
                    Integer.valueOf(item[0]),
                            item[1],
                            item[2],
                            DateUtil.stringToDate(item[3]),
                            item[4],
                            item[5]
            ));
        }

        // Filter data based on search text
        for (Timesheet item : timesheets) {
            if (item.getDate().toString().toLowerCase().contains(searchText)) {
                tv_timesheets.getItems().add(item);
            }
        }
        // Set timesheet count
        label_timesheetCount.setText(String.valueOf(tv_timesheets.getItems().size()));
    }

    @FXML
    void setTimeInClicked(ActionEvent event) throws Exception {
        String[] currentEmployee = new CSVEmployeeRepository().getEmployeeRecordByID(CurrentUser.getEmployeeNumber());

        // Create a Stage for the dialog
        final Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);

        // Create a VBox to hold the controls
        VBox dialogVbox = new VBox(20);
        dialogVbox.setAlignment(Pos.CENTER); // Center align the VBox

        // Get the current time in HH:mm format
        String currentTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));

        // Create a TextField with the current time as default value
        TextField textField = new TextField(currentTime);
        textField.setMaxWidth(150); // Set max width to limit TextField width

        // Create a Button to confirm the selection
        Button confirmButton = new Button("Confirm");
        confirmButton.setMaxWidth(Double.MAX_VALUE); // Set max width to make it full width
        confirmButton.setOnAction(e -> {
            // Retrieve the selected time from the TextField
            String selectedTime = textField.getText();

            // Print or use the selected time as needed
            System.out.println("Selected Time: " + selectedTime);


            // Save the timesheet
            try {
                if (!(isTimesheetDateExist())) {
                    new CSVTimesheetRepository().createTimesheet(new Timesheet(Integer.valueOf(currentEmployee[0]),currentEmployee[1],currentEmployee[2], new Date(),textField.getText(),"00:00"));
                } else {
                    new Alert(Alert.AlertType.ERROR, "You have already set time in today...").show();
                }

                // Refresh the ui
                initialize(null,null);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }

            // Refresh the ui
            initialize(null,null);

            // Close the dialog
            dialog.close();
        });

        // Add the TextField and Button to the VBox
        dialogVbox.getChildren().addAll(textField, confirmButton);

        // Create the Scene
        Scene dialogScene = new Scene(dialogVbox, 300, 200);

        // Set the Scene for the dialog
        dialog.setScene(dialogScene);

        // Show the dialog
        dialog.show();
    }

    @FXML
    void setTimeOutClicked(ActionEvent event) throws Exception {
        String[] currentEmployee = new CSVEmployeeRepository().getEmployeeRecordByID(CurrentUser.getEmployeeNumber());

        // Create a Stage for the dialog
        final Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);

        // Create a VBox to hold the controls
        VBox dialogVbox = new VBox(20);
        dialogVbox.setAlignment(Pos.CENTER); // Center align the VBox

        // Get the current time in HH:mm format
        String currentTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));

        // Create a TextField with the current time as default value
        TextField textField = new TextField(currentTime);
        textField.setMaxWidth(150); // Set max width to limit TextField width

        // Create a Button to confirm the selection
        Button confirmButton = new Button("Confirm");
        confirmButton.setMaxWidth(Double.MAX_VALUE); // Set max width to make it full width
        confirmButton.setOnAction(e -> {
            // Retrieve the selected time from the TextField
            String selectedTime = textField.getText();

            // Print or use the selected time as needed
            System.out.println("Selected Time: " + selectedTime);


            // Save the timesheet
            try {
                if ((new CSVTimesheetRepository().isTimesheetTimeOutZero(CurrentUser.getEmployeeNumber(),DateUtil.dateToString(new Date())))) {
                    new CSVTimesheetRepository().modifyTimesheet(CurrentUser.getEmployeeNumber(),new Date(),new String[] {
                            currentEmployee[0],
                            currentEmployee[1],
                            currentEmployee[2],
                            DateUtil.dateToString(new Date()),
                            new CSVTimesheetRepository().getTimesheetByDate(new Date()).getTimeIn(),
                            textField.getText()
                    });
                    System.out.println("Update successfully");
                    System.out.println("The text is " + textField.getText());
                } else {
                    new Alert(Alert.AlertType.ERROR, "You have already set time out today...").show();
                }

                // Refresh the ui
                initialize(null,null);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }

            // Refresh the ui
            initialize(null,null);

            // Close the dialog
            dialog.close();
        });

        // Add the TextField and Button to the VBox
        dialogVbox.getChildren().addAll(textField, confirmButton);

        // Create the Scene
        Scene dialogScene = new Scene(dialogVbox, 300, 200);

        // Set the Scene for the dialog
        dialog.setScene(dialogScene);

        // Show the dialog
        dialog.show();
    }

    public void profileClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeeProfileScene(actionEvent);
    }

    public void timesheetClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeeTimesheetScene(actionEvent);
    }

    public void leaveRequestClicked(ActionEvent actionEvent) throws IOException {
        SceneController.leavesScene(actionEvent);
    }

    public void payslipClicked(ActionEvent actionEvent) throws IOException {
        SceneController.employeePayslipScene(actionEvent);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setCellValueFactoryTableColumns();

        try {
            List<String[]> data = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
            data.remove(0); // remove the headers.

            ArrayList<Timesheet> timesheets = new ArrayList<>();

            for (int i = 0; i < data.size(); i++) {
                if (CurrentUser.getEmployeeNumber() == Integer.valueOf(data.get(i)[0])) {
                    Timesheet timesheet = new Timesheet(Integer.valueOf(data.get(i)[0]),
                            data.get(i)[1],
                            data.get(i)[2],
                            DateUtil.stringToDate(data.get(i)[3]),
                            data.get(i)[4],
                            data.get(i)[5]);
                    timesheets.add(timesheet);
                }
            }

            ObservableList<Timesheet> list = FXCollections.observableArrayList(timesheets);
            tv_timesheets.setItems(list);

            // Set timesheet count
            label_timesheetCount.setText(String.valueOf(tv_timesheets.getItems().size()));

            // Add Search Text Field Listener
            tf_search.textProperty().addListener((observable, oldValue, newValue) -> {
                System.out.println("textfield changed from " + oldValue + " to " + newValue);
                try {
                    searchClicked(new ActionEvent());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }



    public void setCellValueFactoryTableColumns() {
        tc_employeeNumber.setCellValueFactory(new PropertyValueFactory<Timesheet, Integer>("employeeNumber"));
        tc_lastName.setCellValueFactory(new PropertyValueFactory<Timesheet, String>("lastName"));
        tc_firstName.setCellValueFactory(new PropertyValueFactory<Timesheet, String>("firstName"));
        tc_date.setCellValueFactory(new PropertyValueFactory<Timesheet, String>("date"));
        tc_time_in.setCellValueFactory(new PropertyValueFactory<Timesheet, String>("timeIn"));
        tc_time_out.setCellValueFactory(new PropertyValueFactory<Timesheet, String>("timeOut"));
    }

    public boolean isTimesheetDateExist() throws Exception {
        return new CSVTimesheetRepository().isTimesheetExist(DateUtil.dateToString(new Date()), CurrentUser.getEmployeeNumber());
    }

    public void searchAction(ActionEvent actionEvent) throws Exception {
        searchClicked(actionEvent);
    }
}
