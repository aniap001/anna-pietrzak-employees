package com.exercise.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.exercise.model.EmployeeProject;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

class FileParserTest {

    private final FileParser parser = new FileParser();

    @TempDir 
    Path tempDir;

    // Helper to create a temp file with content
    private Path createTempFile(String content) throws IOException {
        Path tempFile = tempDir.resolve("test.csv");
        Files.write(tempFile, content.getBytes());
        return tempFile;
    }

    @Test
    void testParseSingleRow() throws IOException {
        String csv = "101,1,2025-01-01,2025-01-10";
        Path file = createTempFile(csv);
        List<EmployeeProject> projects = parser.parseEmployeeProjects(file.toString());

        assertEquals(1, projects.size());
        EmployeeProject ep = projects.get(0);
        assertEquals(101, ep.getEmpId());
        assertEquals(1, ep.getProjectId());
        assertEquals(LocalDate.of(2025, 1, 1), ep.getDateFrom());
        assertEquals(LocalDate.of(2025, 1, 10), ep.getDateTo());
    }

    @Test
    void testParseMultipleDateFormats() throws IOException {
        String csv = """
                101,1,2025-01-01,2025-01-10
                102,1,01/02/2025,10/02/2025
                103,1,03-03-2025,12-03-2025
                104,1,20250401,20250410
                """;
        Path file = createTempFile(csv);
        List<EmployeeProject> projects = parser.parseEmployeeProjects(file.toString());

        assertEquals(4, projects.size());
        assertEquals(LocalDate.of(2025,2,1), projects.get(1).getDateFrom());
        assertEquals(LocalDate.of(2025,3,12), projects.get(2).getDateTo());
        assertEquals(LocalDate.of(2025,4,10), projects.get(3).getDateTo());
    }

    @Test
    void testParseNullOrEmptyDates() throws IOException {
        String csv = """
                101,1,,2025-01-10
                102,1,2025-02-01,NULL
                """;
        Path file = createTempFile(csv);
        List<EmployeeProject> projects = parser.parseEmployeeProjects(file.toString());

        assertEquals(2, projects.size());
        // NULL or empty should default to today
        assertEquals(LocalDate.now(), projects.get(0).getDateFrom());
        assertEquals(LocalDate.now(), projects.get(1).getDateTo());
    }

    @Test
    void testParseInvalidDate() throws IOException {
        String csv = """
                101,1,invalid-date,2025-01-10
                102,1,2025-02-01,NULL
                """;
        Path file = createTempFile(csv);

        List<EmployeeProject> projects = parser.parseEmployeeProjects(file.toString());

        assertEquals(0, projects.size());
    }
}
