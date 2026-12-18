package com.multithreading;

class Mythread5 extends Thread{
	 public void run() {
		 System.out.println( Thread.currentThread().getName());
		 
		 System.out.println(   Thread.currentThread().getPriority());
	 }
}



public class ThreadDemo5 {

	public static void main(String[] args) {
		
		 Mythread5 t1 = new Mythread5();

	        Mythread5 t2 = new Mythread5();

	        t1.setPriority(1);

	        t2.setPriority(10);

	        t1.start();

	        t2.start();
	
	}

}
