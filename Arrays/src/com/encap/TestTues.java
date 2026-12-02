package com.encap;
import java.util.Scanner;
public class TestTues {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			System.out.println("in try");
			System.out.println(10/0);
		}catch(ArithmeticException e) {
			System.out.println("in catch-1");
			System.err.println(e);
		}
		
		try {
			int a []= {1,2,3};
			int k =a[5];
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("in cathc-2");
			System.err.println(e);
		}
		try {
			String a=null;
			int b=a.length();
		}catch(NullPointerException e){
			System.out.println("in catch-3");
			System.err.println(e);
			
		}try {
			Scanner sc= new Scanner(System.in);
			System.out.println("enter a num:");
			int a=sc.nextInt();
			}
		catch(Exception e) {
			System.err.println("in catch-4");
			System.out.println(e);
		}
		
	}

}
