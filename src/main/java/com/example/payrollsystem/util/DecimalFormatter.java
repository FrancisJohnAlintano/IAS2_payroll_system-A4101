package com.example.payrollsystem.util;

import java.text.DecimalFormat;

public class DecimalFormatter {
    public static String formatToTwoDecimals(double value) {
        DecimalFormat df = new DecimalFormat("#.##");
        return df.format(value);
    }
}
