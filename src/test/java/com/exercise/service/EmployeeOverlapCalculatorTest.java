
package com.exercise.service;

import com.exercise.model.EmployeePair;
import com.exercise.model.EmployeeProject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;


class EmployeeOverlapCalculatorTest {

    private final EmployeeOverlapCalculator calculator = new EmployeeOverlapCalculator();

    @Test
    void testNoOverlap() {

        List<EmployeeProject> projects = Arrays.asList(
            new EmployeeProject(1, 100, LocalDate.of(2023,1,1), LocalDate.of(2023,1,10)),
            new EmployeeProject(2, 100, LocalDate.of(2023,2,1), LocalDate.of(2023,2,10))
        );

        Map<EmployeePair, Long> result = calculator.findEmployeesWhoWorkedTogetherTheLongest(projects);
        EmployeePair expectedPair = new EmployeePair(1, 2);
        assertEquals(0, result.get(expectedPair));
    }

    @Test
    void testSimpleOverlapOneProject() {
        List<EmployeeProject> projects = Arrays.asList(
            new EmployeeProject(101, 1, LocalDate.of(2023,1,1), LocalDate.of(2023,1,10)),
            new EmployeeProject(102, 1, LocalDate.of(2023,1,5), LocalDate.of(2023,1,15))
        );

        Map<EmployeePair, Long> result = calculator.findEmployeesWhoWorkedTogetherTheLongest(projects);

        EmployeePair expectedPair = new EmployeePair(101, 102);
        assertTrue(result.containsKey(expectedPair));
        assertEquals(6, result.get(expectedPair)); // inclusive overlap: Jan 5-10 => 6 days
    }

    @Test
    void testSingleDayOverlap() {
        List<EmployeeProject> projects = Arrays.asList(
            new EmployeeProject(101, 1, LocalDate.of(2023,1,1), LocalDate.of(2023,1,10)),
            new EmployeeProject(102, 1, LocalDate.of(2023,1,10), LocalDate.of(2023,1,15))
        );

        Map<EmployeePair, Long> result = calculator.findEmployeesWhoWorkedTogetherTheLongest(projects);
        EmployeePair expectedPair = new EmployeePair(101, 102);
        assertEquals(1, result.get(expectedPair));
    }

    @Test
    void testMultipleProjectsOverlap() {
        List<EmployeeProject> projects = Arrays.asList(
                new EmployeeProject(101, 1, LocalDate.of(2025,1,1), LocalDate.of(2025,1,10)),
                new EmployeeProject(102, 1, LocalDate.of(2025,1,5), LocalDate.of(2025,1,15)),
                new EmployeeProject(101, 2, LocalDate.of(2025,2,1), LocalDate.of(2025,2,10)),
                new EmployeeProject(102, 2, LocalDate.of(2025,2,5), LocalDate.of(2025,2,15))
        );

        Map<EmployeePair, Long> result = calculator.findEmployeesWhoWorkedTogetherTheLongest(projects);
        EmployeePair expectedPair = new EmployeePair(101, 102);
        // Overlap project 1: 6 days, project 2: 6 days => total 12 days
        assertEquals(12, result.get(expectedPair));
    }

    @Test
    void testEmptyList() {
        List<EmployeeProject> projects = new ArrayList<>();
        Map<EmployeePair, Long> result = calculator.findEmployeesWhoWorkedTogetherTheLongest(projects);
        assertTrue(result.isEmpty());
    }

    @Test
    void testMultipleMaxPairs() {
        List<EmployeeProject> projects = Arrays.asList(
            new EmployeeProject(501, 1, LocalDate.of(2025, 1, 1), LocalDate.of(2025, 1, 10)),
            new EmployeeProject(502, 1, LocalDate.of(2025, 1, 5), LocalDate.of(2025, 1, 15)),
            new EmployeeProject(503, 1, LocalDate.of(2025, 2, 1), LocalDate.of(2025, 2, 10)),
            new EmployeeProject(504, 1, LocalDate.of(2025, 2, 5), LocalDate.of(2025, 2, 15))
        );

        Map<EmployeePair, Long> result = calculator.findEmployeesWhoWorkedTogetherTheLongest(projects);

        // Both pairs should have same max overlap (6 days)
        EmployeePair pair1 = new EmployeePair(501, 502);
        EmployeePair pair2 = new EmployeePair(503, 504);

        assertTrue(result.containsKey(pair1));
        assertTrue(result.containsKey(pair2));
        assertEquals(6, result.get(pair1));
        assertEquals(6, result.get(pair2));
    }
    @Test
    void testMultiplePairsSameOverlap() {
        List<EmployeeProject> projects = Arrays.asList(
            new EmployeeProject(1, 100, LocalDate.of(2021,1,1), LocalDate.of(2021,1,10)),
            new EmployeeProject(2, 100, LocalDate.of(2021,1,1), LocalDate.of(2021,1,10)),
            new EmployeeProject(3, 100, LocalDate.of(2021,1,1), LocalDate.of(2021,1,10))
        );
        Map<EmployeePair, Long> result = calculator.findEmployeesWhoWorkedTogetherTheLongest(projects);
        assertEquals(3, result.size());
        for (Long days : result.values()) {
            assertEquals(10, days); // Each pair should have 10 days overlap
        }
    }

}
