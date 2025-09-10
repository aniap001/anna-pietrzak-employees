# Employee Overlap Calculator

This Java project identified the pair of employees who have worked together on common projects for the longest period of time.

The project takes a test.csv file as an input and returns all the pairs of employees who worked together the longest. 

## Features

- Supports multiple date formats (`yyyy-MM-dd`, `dd/MM/yyyy`, etc.)
- Handles `NULL` end dates (treated as today)
- Computes total overlapping days across multiple projects
- Calculates the overlap inclusive of the start and end day of the overlapping periods
- Unit tested using JUnit 5

## Project Structure

- src/main/java # Production code
- src/main/resources # Input CSV files
- src/test/java # Unit tests
- src/test/resources # Test CSV files

## Input

The input CSV should have four coma-separated values per row:

EmpID, ProjectID, DateFrom, DateTo

- `EmpID` – Employee ID (integer)  
- `ProjectID` – Project ID (integer)  
- `DateFrom` – Start date (any supported format)  
- `DateTo` – End date (any supported format, or `NULL` for ongoing projects)  

# Output 

An example of an output could be:

Employees 101 - 102 worked together for 6 days.