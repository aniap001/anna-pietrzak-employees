package com.exercise.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.exercise.model.EmployeePair;
import com.exercise.model.EmployeeProject;

public class EmployeeOverlapCalculator {

        private static final Logger logger = LoggerFactory.getLogger(EmployeeOverlapCalculator.class);

    public Map<EmployeePair, Long> findEmployeesWhoWorkedTogetherTheLongest (List<EmployeeProject> employeeProjects) {

        if (employeeProjects == null || employeeProjects.isEmpty()) {
            logger.warn("Employee projects list is null or empty.");
            return Collections.emptyMap();
        }

        Map<Integer, List<EmployeeProject>> employeesGroupedByProjects = new HashMap<>();
        // Group employees by projectId
        for (EmployeeProject ep : employeeProjects) {
            if (!employeesGroupedByProjects.containsKey(ep.getProjectId())) {
                employeesGroupedByProjects.put(ep.getProjectId(), new ArrayList<>());
            }
            employeesGroupedByProjects.get(ep.getProjectId()).add(ep);
        }

        //find total overlapping days for each pair of employees across all projects
        Map<EmployeePair, Long> totalOverlapDaysByPair = findOverlappingDaysByPair(employeesGroupedByProjects);


        return findLongestPair(totalOverlapDaysByPair);
    }

    private Map<EmployeePair, Long> findOverlappingDaysByPair(Map<Integer, List<EmployeeProject>> employeesGroupedByProjects) {
        Map<EmployeePair, Long> totalOverlapDaysByPair = new HashMap<>();
        
        for (List<EmployeeProject> employees : employeesGroupedByProjects.values()) {
    
            for (int i = 0; i < employees.size() - 1; i++) {
                for (int j = i + 1; j < employees.size(); j++) {
                    EmployeeProject ep1 = employees.get(i);
                    EmployeeProject ep2 = employees.get(j);
                    long overlapDays = calculateOverlappingDays(ep1, ep2);
                    EmployeePair pair = new EmployeePair(ep1.getEmpId(), ep2.getEmpId());
                    totalOverlapDaysByPair.put(pair, totalOverlapDaysByPair.getOrDefault(pair, 0L) + overlapDays);
                }
            }
        }
        return totalOverlapDaysByPair;
    }

    // calculate overlapping days between two date ranges
    private long calculateOverlappingDays(EmployeeProject ep1, EmployeeProject ep2) {
        LocalDate startOverlap = ep1.getDateFrom().isAfter(ep2.getDateFrom()) ? ep1.getDateFrom() : ep2.getDateFrom();
        LocalDate endOverlap = ep1.getDateTo().isBefore(ep2.getDateTo()) ? ep1.getDateTo() : ep2.getDateTo();
        return !startOverlap.isAfter(endOverlap) ? ChronoUnit.DAYS.between(startOverlap, endOverlap) + 1 : 0;
    }

    //find the longest working pair
    private Map<EmployeePair, Long> findLongestPair(Map<EmployeePair, Long> overlapByPair) {
        long longestOverlap = Collections.max(overlapByPair.values());

        return overlapByPair.entrySet()
                .stream()
                .filter(e -> e.getValue() == longestOverlap)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

}