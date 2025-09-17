package com.example.payrollsystem.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {
    public static Date stringToDate(String dateString) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        try {
            // Try parsing with "MM/dd/yyyy" format
            return dateFormat.parse(dateString);
        } catch (ParseException e) {
            // If parsing fails, try parsing with "yyyy-MM-dd" format
            dateFormat.applyPattern("yyyy-MM-dd");
            return dateFormat.parse(dateString);
        }
    }

    public static String dateToString(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy");
        return simpleDateFormat.format(date);
    }

    public static String getYear(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy");
        return simpleDateFormat.format(date);
    }

    public static int getDayDifference(Date startDate, Date endDate) {

        long differenceMillis = endDate.getTime() - startDate.getTime();
        int converToDay = Math.toIntExact((differenceMillis / (1000 * 60 * 60 * 24)));
        // Convert milliseconds to days
        return  converToDay == 0
                ? 1
                : converToDay;
    }
}
