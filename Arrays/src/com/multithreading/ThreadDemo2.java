package com.multithreading;
//Implementing Runnable interface.

class MyThread1  implements Runnable{
	public void run() {
		
		System.out.println("runnable thread is running");
		
	}
}


public class ThreadDemo2 {

	public static void main(String[] args) {
	
		 MyThread1 obj= new MyThread1();
		 Thread t = new Thread(obj);
		 t.start();
	}

}
