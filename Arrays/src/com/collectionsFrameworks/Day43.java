package com.collectionsFrameworks;

import java.util.LinkedList;
import java.util.List;

public class Day43 {

	public static void main(String[] args) {
		List<String> c= new LinkedList<>();
		c.add("rohit");
		c.add("ravi");
		c.add("rahul");
		c.add("ram");
		c.add("roy");
		c.add("raja");
		c.add("raju");
		c.add("ramana");
		c.add(1,"kalama");
		System.out.println(c);
		c.remove("ravi");
		System.out.println(c);
		
		

	}

}
