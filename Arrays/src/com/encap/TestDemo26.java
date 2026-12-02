package com.encap;

import java.util.Scanner;

//26/11/26
public class TestDemo26 {

	public static void main(String[] args) throws KalpanaException {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("enter age:");
			int age= sc.nextInt();
			if(age>18) {
				System.out.println("your  eligible for voting");
				
			}else {
			throw new KalpanaException("you have time to vote");
			
			}
		}
		
		

	}

}
