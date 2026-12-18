package com.multithreading;


//run and start methods


class MyThread2 extends Thread {

    public void run() {

        System.out.println("Thread running");

    }

}

public class ThreadDemo3 {

	public static void main(String[] args) {
		   MyThread2 t = new MyThread2();

	        t.start();

	        System.out.println("Main Thread");

	}

}
