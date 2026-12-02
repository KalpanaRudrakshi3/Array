package com.encap;

public class TestDemo22 {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println(hello());
		
	}
		
	  static int hello(){
		try {
			System.out.println("in try");
			return 111;	
		}catch(Exception e) {
			System.out.println("in catch");
			return 222;
			
		}
	}

}
