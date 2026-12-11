package com.collectionsFrameworks;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Mirror43 {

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
		
		Iterator<String> itr= c.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		
		System.out.println("-------------------------------------");
		
		
		
		ListIterator<String>litr = c.listIterator();
		while(litr.hasNext()) {
			System.out.println(litr.next());
		}
		
		System.out.println("--------------------------");
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
		
		

	}

}
