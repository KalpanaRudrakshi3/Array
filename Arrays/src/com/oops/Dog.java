package com.oops;

public class Dog implements Animal {
	@Override
	public void sound() {
		System.out.println("dog sounds like bow bow");
	}
	
	@Override
	public void sleep() {
		System.out.println("dog can sleep at day time and help in night time");
	}
	
	@Override
	public void eat() {
		System.out.println("dog eats non veg");
	}
	
	@Override
	public void walk() {
		System.out.println("dog can walk but mostly run like anything");
	}
	

}
