package com.oops;

public class Maincls {

	public static void main(String[] args) {
		 EmployeeService e1 =
	                new PermanentEmployee(101, "Vishwa", 30000);

	        EmployeeService e2 =
	                new ContractEmployee(102, "Rahul", 25000);

	        EmployeeService e3 =
	                new PermanentEmployee(103, "Priya", 40000);


	       

	        EmployeeService[] employees = {e1, e2, e3};


	      

	        for (EmployeeService emp : employees) {

	            System.out.println("\n----------------------");

	            emp.addEmp();

	            emp.checkSal();

	            emp.grantPromotion();

	            emp.deleteEmp();

	        }
		

	}

}
