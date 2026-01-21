package com.wipro.erms.util;

public class EmployeeNotFoundException extends Exception {

    @Override
    public String toString() {
        return "Employee ID does not exist.";
    }
}
