	package com.wipro.erms.service;
	import java.util.ArrayList;
	import com.wipro.erms.entity.Employee;
	import com.wipro.erms.entity.SalaryRecord;
	import com.wipro.erms.entity.PerformanceRecord;
	import com.wipro.erms.util.DuplicateEmployeeException;
	import com.wipro.erms.util.EmployeeNotFoundException;
	import com.wipro.erms.util.InvalidUpdateException;
	import com.wipro.erms.util.RecordNotFoundException;
	public class EmployeeRecordService {
	    private ArrayList<Employee> employees;
	    private ArrayList<SalaryRecord> salaryRecords;
	    private ArrayList<PerformanceRecord> performanceRecords;
	    public EmployeeRecordService(ArrayList<Employee> employees,
	                                 ArrayList<SalaryRecord> salaryRecords,
	                                 ArrayList<PerformanceRecord> performanceRecords) {
	        this.employees = employees;
	        this.salaryRecords = salaryRecords;
	        this.performanceRecords = performanceRecords;
	    }
	    public void addEmployee(Employee emp) throws DuplicateEmployeeException {
	        for (Employee e : employees) {
	            if (e.getEmployeeId().equals(emp.getEmployeeId())) {
	                throw new DuplicateEmployeeException();
	            }
	        }
	        employees.add(emp);
	    }
	    public Employee findEmployee(String employeeId)
	            throws EmployeeNotFoundException {
	
	        for (Employee e : employees) {
	            if (e.getEmployeeId().equals(employeeId)) {
	                return e;
	            }
	        }
	        throw new EmployeeNotFoundException();
	    }
	    public void updateEmployeeDetails(String employeeId,
	                                      String newDesignation,
	                                      String newDepartment)
	            throws EmployeeNotFoundException, InvalidUpdateException {
	
	        if (newDesignation == null || newDepartment == null) {
	            throw new InvalidUpdateException();
	        }
	
	        Employee emp = findEmployee(employeeId);
	        emp.setDesignation(newDesignation);
	        emp.setDepartment(newDepartment);
	    }
	    public void addSalaryRecord(SalaryRecord record)
	            throws EmployeeNotFoundException, InvalidUpdateException {
	
	        findEmployee(record.getEmployeeId());
	
	        if (record.getBasicSalary() < 0 ||
	            record.getAllowances() < 0 ||
	            record.getDeductions() < 0) {
	
	            throw new InvalidUpdateException();
	        }
	
	        double netSalary =
	                record.getBasicSalary()
	              + record.getAllowances()
	              - record.getDeductions();
	
	        record.setNetSalary(netSalary);
	        salaryRecords.add(record);
	    }
	    public void updateSalary(String salaryId,
	                             double newBasic,
	                             double newAllow,
	                             double newDeduct)
	            throws RecordNotFoundException, InvalidUpdateException {
	
	        for (SalaryRecord sr : salaryRecords) {
	            if (sr.getSalaryId().equals(salaryId)) {
	
	                if (newBasic < 0 || newAllow < 0 || newDeduct < 0) {
	                    throw new InvalidUpdateException();
	                }
	
	                sr.setBasicSalary(newBasic);
	                sr.setAllowances(newAllow);
	                sr.setDeductions(newDeduct);
	                sr.setNetSalary(newBasic + newAllow - newDeduct);
	                return;
	            }
	        }
	        throw new RecordNotFoundException();
	    }
	    public void addPerformanceRecord(PerformanceRecord pr)
	            throws EmployeeNotFoundException, InvalidUpdateException {
	
	        findEmployee(pr.getEmployeeId());
	
	        if (pr.getRating() < 0 || pr.getRating() > 10) {
	            throw new InvalidUpdateException();
	        }
	
	        performanceRecords.add(pr);
	    }
	    public double calculateAverageRating(String employeeId)
	            throws EmployeeNotFoundException, RecordNotFoundException {
	
	        findEmployee(employeeId);
	
	        double total = 0;
	        int count = 0;
	
	        for (PerformanceRecord pr : performanceRecords) {
	            if (pr.getEmployeeId().equals(employeeId)) {
	                total += pr.getRating();
	                count++;
	            }
	        }
	
	        if (count == 0) {
	            throw new RecordNotFoundException();
	        }
	
	        return total / count;
	    }
	    public double computeYearlySalary(String employeeId)
	            throws EmployeeNotFoundException, RecordNotFoundException {
	
	        findEmployee(employeeId);
	
	        double total = 0;
	        boolean found = false;
	
	        for (SalaryRecord sr : salaryRecords) {
	            if (sr.getEmployeeId().equals(employeeId)) {
	                total += sr.getNetSalary();
	                found = true;
	            }
	        }
	
	        if (!found) {
	            throw new RecordNotFoundException();
	        }
	
	        return total;
	    }
	    public String generateEmployeeSummary(String employeeId)
	            throws EmployeeNotFoundException, RecordNotFoundException {
	
	        Employee emp = findEmployee(employeeId);
	
	        double avgRating = calculateAverageRating(employeeId);
	        double totalSalary = computeYearlySalary(employeeId);
	
	        return "Employee ID: " + emp.getEmployeeId() + "\n"
	             + "Name: " + emp.getName() + "\n"
	             + "Designation: " + emp.getDesignation() + "\n"
	             + "Department: " + emp.getDepartment() + "\n"
	             + "Average Rating: " + avgRating + "\n"
	             + "Total Salary: " + totalSalary;
	    }
	}
