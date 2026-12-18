package com.multithreading;

//Extending Thread class.
class Mythread extends Thread{
	
	public void run() {
		
		System.out.println("thread is running");
	}
	
}


public class ThreadDemo1 {

	public static void main(String[] args) {
		
		 Mythread t= new  Mythread();
		 t.start();
	}

}
