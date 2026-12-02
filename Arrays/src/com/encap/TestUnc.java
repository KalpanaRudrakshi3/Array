package com.encap;

public class TestUnc {

	public static void main(String[] args) {
		System.out.println("main method started");
		try{
			System.out.println("in try");
//			System.out.println(10/0);
//			System.out.println(10/2);
//			System.exit(0);
//          System.out.println(10.5/0.0);//Infinity
//			System.out.println(10/0.0);//Infinity
//			System.out.println(10.0/0);//Infinity
//			System.out.println(0/0);//java.lang.ArithmeticException
//			System.out.println(0.0/0.0);//NaN
//			System.out.println(0/0.0);//NaN
//			System.out.println(0.0/0);//nan
			System.out.println("hello");	
		}catch(Exception e){
			System.out.println("in catch");
			System.out.println(e);
		}
		finally {
			System.out.println("finally");
		}
System.out.println("main method ended");
	}

}
