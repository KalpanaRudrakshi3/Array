package com.multithreading;

public class TestThread2 {

	public static void main(String[] args) {
	System.out.println(Thread.currentThread());
	System.out.println("main method started");
	TestThread2 t2= new TestThread2();
	t2.hello();
	
	for(int i=0; i<=10; i++) {
		System.out.println("main:"+i);
	}

	}

	void hello() {
		System.out.println(Thread.currentThread());
		System.out.println("hello");
		
		
		for(int i=0; i<=10; i++) {
			System.out.println("run:"+i);
		}
	}
	
}
