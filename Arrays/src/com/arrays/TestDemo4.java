package com.arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestDemo4 {

	public static void main(String[] args) {
Collection<String> boys= new ArrayList<>();
		
		boys.add("vishwa");
		boys.add("rohit");
		boys.add("ravi");
		boys.add("mohan");
		boys.add("abhi");
		
		
		 Iterator<String>itr=boys.iterator();
		 
		 while(itr.hasNext()) {
			 System.out.println(itr.next() );
		 }
		 
		 
//		for(String b:boys) {
//			System.out.println(b);
//		}
//		System.out.println(boys);	

	}

}
