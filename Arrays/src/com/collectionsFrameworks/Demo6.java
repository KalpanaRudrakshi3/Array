package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;
//import java.util.Iterator;

public class Demo6 {

	public static void main(String[] args) {
		Collection<String> boys= new ArrayList<>();
		boys.add("ravi");
		boys.add("ram");
		boys.add("rohti");
		boys.add("rahul");
		boys.add("roy");
		
		
		Collection<String> girls= new ArrayList<>();
		girls.add("kalpana");
		girls.add("kavya");
		girls.add("kamala");
		girls.add("kalyani");
		girls.add("kusu");
		
		System.out.println(boys);
		System.out.println(girls);
		
		Collection<String> students= new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);
		boys.clear();
		System.out.println(students);
		
		System.out.println(boys);
		
		
		Collection<String> kids= new ArrayList<>();
		kids.add("ammu");
		
		students.addAll(kids);
		
		System.out.println(kids);
		System.out.println(students.contains("ravi"));
		System.out.println(students.containsAll(boys));
		System.out.println(students.containsAll(kids));
	}

}
