package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;
//import java.util.Iterator;

public class Demo5 {

	public static void main(String[] args) { 
	Collection<Object> c= new ArrayList<>();
	c.add(13);
	c.add("kalpana");
	c.add('a');
	c.add(13.9);
	c.add(13.9f);
	
	
	
//	Iterator<Object> itr= c.iterator();
//	
//	while(itr.hasNext()) {
//		System.out.println(itr.next());
//	}
	
	
	
	for(Object i:c) {
		System.out.println(i);
	}
	
	System.out.println(c);
 
	}

}
