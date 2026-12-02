package com.encap;

import java.util.Scanner;

public class TestUnchecked {

	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("enter a number");
	int a= sc.nextInt();
	
	System.out.println("enter another number");
	int b=sc.nextInt();
	System.out.println(a/b);
	
	}

}
