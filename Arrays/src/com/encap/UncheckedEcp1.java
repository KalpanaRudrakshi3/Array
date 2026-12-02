package com.encap;

public class UncheckedEcp1 {

	public static void main(String[] args) {
		try {
			System.out.println("in try");
//			System.out.println(10/2);
			System.out.println(0/0.0);
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
		finally {
			System.out.println("in fially");
		}

	}

}
