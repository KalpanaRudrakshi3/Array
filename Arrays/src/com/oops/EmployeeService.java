package com.oops;



public  abstract class EmployeeService implements EmployeePortal {
	
    int empId;
    String empName;
    double salary;

    // Constructor
    EmployeeService(int empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    // Add Employee
    public void addEmp() {
        System.out.println("Employee Added Successfully");
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
    }

    // Delete Employee
    public void deleteEmp() {
        System.out.println("Employee Deleted: " + empName);
    }

    // Check Salary
    public void checkSal() {
        System.out.println("Employee Salary: " + salary);
    }

    // Grant Promotion
    public void grantPromotion() {
        salary = salary + 5000;
        System.out.println("Promotion Granted to: " + empName);
        System.out.println("Updated Salary: " + salary);
    }
}
