package com.exercise;

import java.net.URL;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.exercise.model.EmployeePair;
import com.exercise.model.EmployeeProject;
import com.exercise.service.EmployeeOverlapCalculator;
import com.exercise.util.FileParser;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    public static void main(String[] args) {
        logger.info("Starting Employee Overlap Calculator...");

        FileParser fileParser = new FileParser();
        URL resource = Main.class.getClassLoader().getResource("test.csv");
        List<EmployeeProject> employeeProjects = fileParser.parseEmployeeProjects(resource.getPath());

        EmployeeOverlapCalculator calculator = new EmployeeOverlapCalculator();
        Map<EmployeePair, Long> longestPairs = calculator.findEmployeesWhoWorkedTogetherTheLongest(employeeProjects);

        // Print the results
        for (Map.Entry<EmployeePair, Long> entry : longestPairs.entrySet()) {
            logger.info("Employees {} - {} worked together for {} days.", entry.getKey().getEmpId1(), entry.getKey().getEmpId2(), entry.getValue());
        }
    }
}