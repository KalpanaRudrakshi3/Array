package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;


public class TestDemo1 {

	public static void main(String[] args) {
	Collection<Object> c= new ArrayList<>();
	c.add("kalpana");
	c.add("java");
	c.add(100);
	c.add('i');           
	c.add(33.5);
	c.add(33.5f);
	
//	for(Object i:c) {
//		System.out.println(i);
//	}
	Iterator<Object> itr=c.iterator();
	
	while(itr.hasNext()) {
		System.out.println(itr.next());
	}
	
	 System.out.println(c);
	

	}

}
