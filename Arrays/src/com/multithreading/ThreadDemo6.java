package com.multithreading;

class MyThread6 extends Thread{
	
	public void run() {
		System.out.println("daemon thread");
	}
}

public class ThreadDemo6 {

	public static void main(String[] args) {
	
		
		MyThread6 t = new MyThread6();

		
        t.setDaemon(true);

        t.start();

	}

}
