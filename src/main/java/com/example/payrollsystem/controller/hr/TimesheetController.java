package com.example.payrollsystem.controller.hr;

import com.example.payrollsystem.controller.SceneController;
import com.example.payrollsystem.csv.CSVUtil;
import com.example.payrollsystem.model.CurrentUser;
import com.example.payrollsystem.model.Timesheet;
import com.example.payrollsystem.path.CSVFileNames;
import com.example.payrollsystem.util.DateUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class TimesheetController implements Initializable {

    @FXML
    private Label label_timesheetCount;

    @FXML
    private TableColumn<Date, Timesheet> tc_date;

    @FXML
    private TableColumn<Integer, Timesheet> tc_employeeNumber;

    @FXML
    private TableColumn<String, Timesheet> tc_firstName;

    @FXML
    private TableColumn<String, Timesheet> tc_lastName;

    @FXML
    private TableColumn<String, Timesheet> tc_time_in;

    @FXML
    private TableColumn<String, Timesheet> tc_time_out;

    @FXML
    private TextField tf_search;

    @FXML
    private TableView<Timesheet> tv_timesheets;

    @FXML
    void employeesNavClicked(ActionEvent event) throws IOException {
        SceneController.hrEmployeesListScene(event);
    }

    @FXML
    void leaveRequestsNavClicked(ActionEvent event) throws IOException {
        SceneController.hrLeaveRequestScene(event);
    }

    @FXML
    void logoutClicked(ActionEvent event) throws IOException {
        SceneController.loginScene(event);
    }

    @FXML
    void searchAction(ActionEvent event) throws Exception {
        searchClicked(event);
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
        for (String[] item : list) {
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
            System.out.println(item.getDate().toString());
            if ((searchText).equals(String.valueOf(item.getEmployeeNumber()))) {
                tv_timesheets.getItems().add(item);
            }
            else if (searchText.isEmpty()) {
                tv_timesheets.getItems().add(item);
            }
        }
        // Set timesheet count
        label_timesheetCount.setText(String.valueOf(tv_timesheets.getItems().size()));
    }

    @FXML
    void timesheetsNavClicked(ActionEvent event) throws IOException {
        SceneController.hrTimesheetsScene(event);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            List<String[]> data = CSVUtil.readAllLines(Path.of(CSVFileNames.TIMESHEETS));
            data.remove(0); // remove the headers.

            ArrayList<Timesheet> timesheets = new ArrayList<>();

            for (String[] rowData : data) {
                Timesheet timesheet = new Timesheet(
                        Integer.valueOf(rowData[0]),
                        rowData[1],
                        rowData[2],
                        DateUtil.stringToDate(rowData[3]),
                        rowData[4],
                        rowData[5]);
                timesheets.add(timesheet);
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
}
