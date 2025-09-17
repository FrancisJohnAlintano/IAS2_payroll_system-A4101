package com.example.payrollsystem.util;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class TimesheetUtil {
    public static int getHoursWorkedDifference(String timeIn, String timeOut) {
        try {
            // Trim leading and trailing whitespace from input strings
            timeIn = timeIn.trim();
            timeOut = timeOut.trim();

            // Parse time strings into LocalTime objects
            LocalTime startTime = LocalTime.parse(timeFormatter(timeIn));
            LocalTime endTime = LocalTime.parse(timeFormatter(timeOut));

            // Calculate the difference between start and end times in hours
            long hoursWorked = startTime.until(endTime, ChronoUnit.HOURS);

            // Calculate the difference between start and end times in minutes
            long minutesWorked = startTime.until(endTime, ChronoUnit.MINUTES);

            // Adjust the hours if there are remaining minutes
            if (minutesWorked % 60 != 0) {
                hoursWorked++;
            }
            return (int) hoursWorked;
        }
        catch (Exception e) {
            return 0;
        }
    }

    public static String timeFormatter(String string) {
        String[] time = string.split(":");
        String hour = (time[0].charAt(0) != '0'  && time[0].length() <= 1) ? "0" + time[0] : time[0];
        String minutes = time[1];

        return hour + ":" + minutes;
    }
}
