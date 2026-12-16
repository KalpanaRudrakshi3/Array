package com.multithreading;

public class TestThread3  extends Thread{
	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		System.out.println("main method started");
		TestThread3 t2= new TestThread3();
		//t2.run();
		t2.start();
		
		for(int i=0; i<=10; i++) {
			System.out.println("main:"+i);
		}

		}
@Override
		 public void run() {
			System.out.println(Thread.currentThread());
			System.out.println("hello");
			
			
			for(int i=0; i<=10; i++) {
				System.out.println("run:"+i);
			}
		}
		
	}

