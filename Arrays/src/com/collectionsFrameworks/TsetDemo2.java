package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;

 
public class TsetDemo2 {

	public static void main(String[] args) {
		Collection<String> boys= new ArrayList<>();
		
		boys.add("vishwa");
		boys.add("rohit");
		boys.add("ravi");
		boys.add("mohan");
		boys.add("abhi");
		boys.add(null);
		
		Collection<String> girls= new ArrayList<>();
		
		girls.add("kalpana");
		girls.add("komi");
		girls.add("hari");
		girls.add("ramana");
		girls.add("jannu");
		girls.add("lali");
		girls.add("ammu");
		

		System.out.println(boys);
		System.out.println(girls);
		
		System.out.println("_______________________________");
		
		
		Collection<String> students= new ArrayList<>();
		Collection<String> kids= new ArrayList<>();
		
		kids.add("navi");
		
		students.addAll(boys);
		students.addAll(girls);
		
	 boys.clear();
		 System.out.println(students);
	 System.out.println(boys);
		 
 System.out.println(students.contains("rohit"));
	System.out.println(students.containsAll(boys));	
	//Returns true if this collection contains all of the elements in the specified collection.
	System.out.println(students.containsAll(kids));
		
	}
	
	
	

}
