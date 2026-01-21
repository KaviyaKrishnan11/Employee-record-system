package com.wipro.erms.main;

import java.util.ArrayList;

import com.wipro.erms.entity.*;
import com.wipro.erms.service.EmployeeRecordService;
import com.wipro.erms.util.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E001", "Rohan Sharma", "Software Engineer", "IT"));
        employees.add(new Employee("E002", "Meera Nair", "Analyst", "Finance"));

        ArrayList<SalaryRecord> salaryRecords = new ArrayList<>();
        salaryRecords.add(new SalaryRecord("SAL101", "E001", 40000, 5000, 2000, 43000));

        ArrayList<PerformanceRecord> performanceRecords = new ArrayList<>();
        performanceRecords.add(new PerformanceRecord(
                "PR201", "E001", "Jan-Jun 2025", 8.5,
                "Consistent performer"
        ));

        EmployeeRecordService service =
                new EmployeeRecordService(employees, salaryRecords, performanceRecords);

        try {

            service.addEmployee(new Employee("E003", "Arun Das", "Tester", "QA"));
            service.updateEmployeeDetails("E001", "Senior Software Engineer", "IT");

            PerformanceRecord newReview = new PerformanceRecord(
                    "PR202", "E001", "Jul-Dec 2025", 9.2,
                    "Outstanding improvement"
            );

            service.addPerformanceRecord(newReview);

            double avgRating = service.calculateAverageRating("E001");
            System.out.println("Average Rating for E001: " + avgRating);

            String summary = service.generateEmployeeSummary("E001");
            System.out.println(summary);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
