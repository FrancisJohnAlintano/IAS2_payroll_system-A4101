package com.example.payrollsystem.csv;

import com.opencsv.CSVReader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CSVUtil {
    public static List<String[]> readAllLines(Path filePath) throws Exception {
        try (java.io.Reader reader = Files.newBufferedReader(filePath)) {
            try (CSVReader csvReader = new CSVReader(reader)) {
                return csvReader.readAll();
            }
        }
    }
}
