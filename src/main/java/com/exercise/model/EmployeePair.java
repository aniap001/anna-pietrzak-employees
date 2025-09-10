package com.exercise.model;

public class EmployeePair {

    Integer empId1;
    Integer empId2;

    public EmployeePair(Integer empId1, Integer empId2) {
        this.empId1 = empId1;
        this.empId2 = empId2;
    }

    public Integer getEmpId1() {
        return empId1;
    }
    public Integer getEmpId2() {
        return empId2;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof EmployeePair)) return false;
        EmployeePair other = (EmployeePair) obj;
        return (empId1.equals(other.empId1) && empId2.equals(other.empId2)) ||
               (empId1.equals(other.empId2) && empId2.equals(other.empId1));
    }

    @Override
    public int hashCode() {
        return empId1.hashCode() + empId2.hashCode();
    }

}

