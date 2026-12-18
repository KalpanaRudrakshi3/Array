package com.multithreading;

class MyThread4 extends Thread {

    public void run() {

        System.out.println("Child Thread");

    }

}




public class ThreadDemo4 {

	public static void main(String[] args) {

		 MyThread4 t = new MyThread4();

	        t.run();

	        System.out.println("Main Thread");

	}

}
