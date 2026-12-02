package com.encap;

public class TestUncheck23 {

	public static void main(String[] args) {
		
		System.out.println("main method started");
	try {
		System.out.println("in try");
		System.out.println(10/2);
//		System.out.println(10/0);
//		op:main method started
//		in try
//		in finally
//		Exception in thread "main" java.lang.ArithmeticException: / by zero
//			at com.encap.TestUncheck23.main(TestUncheck23.java:10)

	}
	finally {
		System.out.println("in finally");
	}
	System.out.println("main method ended");
	}

}


//op:main method started
//in try
//5
//in finally
//main method ended

	
