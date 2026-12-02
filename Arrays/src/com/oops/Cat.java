package com.oops;

public class Cat implements Animal{
	
	@Override
	public void sound() {
		System.out.println("cat can sounds like meow meow..");
		
	}
	@Override
	public void run() {
		System.out.println("cat can run");
	}
	@Override
	public void eat() {
		System.out.println(" cat can eat rat");
		
	}
	@Override
	public void walk() {
		System.out.println("cat can walk like cat walk");
	}
	

}
