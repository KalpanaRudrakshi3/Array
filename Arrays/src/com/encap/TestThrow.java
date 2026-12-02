package com.encap;

import java.util.Scanner;

public class TestThrow {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a num:");
		int a =sc.nextInt();
		
		System.out.println("enter b num: ");
		int b= sc.nextInt();
		
		//System.out.println(a/b);
		
		if(b!=0) {
			System.out.println(a/b);
		}
		else {
			throw new ArithmeticException("dont send zero");
		}
		System.out.println("main method ended");
		
	}

}
