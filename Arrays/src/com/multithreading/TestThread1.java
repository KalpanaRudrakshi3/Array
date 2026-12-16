package com.multithreading;

public class TestThread1 {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread());
		System.out.println("main method started");
		
		TestThread1 t1= new TestThread1();
		
		t1.hello();
		
		System.out.println("main method ended ");
	}
		
		
	void hello() {
		System.out.println("hello");
	}

	

}
