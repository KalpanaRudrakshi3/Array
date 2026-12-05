package com.collectionsFrameworks;

import java.util.Collection;
import java.util.LinkedList;

public class Testdemo3 {

	public static void main(String[] args) {
		Collection<String> c6= new LinkedList<>();
		 c6.add("Spring boot");
		
		if(c6.isEmpty()) {
			
			
			c6.add("java");
			c6.add("react");
		}
		System.out.println(c6);
			
		
		
		Collection<Integer> c1= new LinkedList<>();
		c1.add(20);
		c1.add(10);
		
		
		System.out.println(c1);
		//31*1+20=51
		//31*51+10=1591
		System.out.println(c1.hashCode());
		System.out.println("______________________1");
		
		Collection<Integer> c2= new LinkedList<>();
		c2.add(10);
		c2.add(20);
		//31*1+10=41
		//31*41+20=1291
		System.out.println(c2);
		System.out.println(c2.hashCode());
		
System.out.println(c1.equals(c2));
System.out.println("__________________2");

Collection<Character> c3= new LinkedList<>();
c3.add('A');
c3.add('B');
System.out.println(c3);
System.out.println(c3.hashCode());


System.out.println("_______________________3");
		
Collection<Character> c4= new LinkedList<>();
c4.add('a');
c4.add('b');
System.out.println(c4);
System.out.println(c4.hashCode());
System.out.println(c3.equals(c4));

System.out.println("__________________4");
Collection<String> c5= new LinkedList<>();
c5.add("cat");
System.out.println(c5.hashCode());
System.out.println("_______________________5");

	}

}
