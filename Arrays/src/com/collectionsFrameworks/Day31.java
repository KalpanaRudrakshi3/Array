package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;

public class Day31 {

	public static void main(String[] args) {
		Collection<Integer> c1= new ArrayList<>();
		c1.add(10);
		c1.add(10);
		c1.add(10);
System.out.println(c1);
		
		
		Collection<Integer> c2= new ArrayList<>();
		c2.add(20);
		c2.add(20);
		c2.add(20);
		System.out.println(c2);
		
		Collection<Integer> c3= new ArrayList<>();
		c3.addAll(c1);
		c3.addAll(c2);
		//System.out.println(c3.removeAll(c1));
	//c3.clear();
		System.out.println(c3);
		
	}

}
