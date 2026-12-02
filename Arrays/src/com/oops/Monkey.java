package com.oops;

public class Monkey implements Animal {
	
	@Override
	public void sound(){
		System.out.println("monkey sounds like kckckc");
	}
	@Override
	public void eat(){
		System.out.println("monkey eats banaba");
	}
	@Override
	public void walk(){
		System.out.println("monkey walk but mostly jump");
	}
	

}
