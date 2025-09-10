package com.exercise.util;

import java.util.ArrayList;
import java.util.List;

import com.exercise.model.EmployeeProject;

import java.io.FileReader;
import java.io.BufferedReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FileParser {

    private static final String[] datePatterns = {
        "yyyy-MM-dd",
        "dd/MM/yyyy",
        "MM/dd/yyyy",
        "yyyy/MM/dd",
        "dd-MM-yyyy",
        "MM-dd-yyyy",
        "yyyyMMdd",
        "ddMMyyyy"
    };


    public List<EmployeeProject> parseEmployeeProjects(String filePath) {
        List<EmployeeProject> employeeProjects = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                employeeProjects.add(parseRow(line));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employeeProjects;
    }

    private EmployeeProject parseRow(String line) {
        String[] parts = line.split(",");
        int empId = Integer.parseInt(parts[0].trim());
        int projectId = Integer.parseInt(parts[1].trim());
        LocalDate dateFrom = parseDate(parts[2].trim());
        LocalDate dateTo = parseDate(parts[3].trim());
        return new EmployeeProject(empId, projectId, dateFrom, dateTo);
    }

    private LocalDate parseDate(String date) throws IllegalArgumentException {
        if (date == null || date.trim().isEmpty() || date.trim().equalsIgnoreCase("NULL")){
            return LocalDate.now();
        }
        for (String pattern : datePatterns) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
                return LocalDate.parse(date.trim(), formatter);
            } catch (Exception e) {
                // Continue to the next pattern
            }
        }
        throw new IllegalArgumentException("Unparseable date: " + date);
    }

}

