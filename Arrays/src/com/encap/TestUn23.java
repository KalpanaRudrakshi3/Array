package com.encap;

public class TestUn23 {

	public static void main(String[] args) {
		System.out.println("main method started");{
			try {
				System.out.println("in try");
				
//				System.out.println(10/0);
//				op:in catch
//				/ by zero
//				main method started
//				in try
//				in finally	
				System.out.println(10/2);
//				op:main method started
//				in try
//				5
//				in finally
				System.exit(0);
//				main method started
//				in try
//				5
			}
			catch(Exception e){
				System.err.println("in catch");
				System.err.println(e.getMessage());
			}
			finally {
				System.out.println("in finally");
			}
		}

	}

}
