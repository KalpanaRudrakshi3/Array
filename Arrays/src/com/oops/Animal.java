package com.oops;

//  interface itself is a abstract or interface by default it is abstract whether we give or not
//Interfaces can't have constructors 
//Interface tells what to do, but not how to do..!
//by default interface methods are public and abstract
//we can't create objects for interfaces
public abstract  interface Animal {
	
	
	//by default interface variables are public final static
	//final variables which we can't change the value
	
	public final static int a=10;
	public static final String orgName="vcube";
	
	 public abstract void sound();
	 
	 public abstract void eat();
	 
	 public abstract void walk();
	
	   public default void sleep() {
		  System.out.println("Animal can sleep");
		  hello();
	  }
	public  default void run() {
		  System.out.println("Animals can run");
		  hello();
	  }
	//static methods are helpful to provide constant utility behavior for the classes
	//static methods we can't override
	//interface methods should called by using interface name only
	public  static void breath() {
		  System.out.println("Animals can breath");
	  }
	 
	//private  methods introduced from 1.9 to avoid duplicate code in default methods
	//Because private methods we can't override
	private void hello() {
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
		
		
	}
	
	 public static void main (String[] args) {
		 System.out.println("main method started");
		 
		// Cannot instantiate the type Animal, we can't create objects for interfaces
		// Animal a= new Animal();
		 
		 
		 
		 
	 }
	


}
