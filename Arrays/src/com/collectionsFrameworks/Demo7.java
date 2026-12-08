package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;

public class Demo7 {

	public static void main(String[] args) {
		Collection<Integer> c1= new LinkedList<>();
		c1.add(20);
		c1.add(10);
		c1.add(30);
		System.out.println(c1.hashCode());
		System.out.println(c1);
		Collection<Integer> c2= new LinkedList<>();
		c2.add(10);
		c2.add(20);
		c2.add(30);
		System.out.println(c2);
		System.out.println(c2.hashCode());
		System.out.println(c1.equals(c2));
		
		Collection<Character> c3= new LinkedList<>();
		c3.add('a');
		
		
		Collection<Character> c4= new LinkedList<>();
		c4.add('B');
		
System.out.println(c3.hashCode());
System.out.println(c4.hashCode());
System.out.println(c3.equals(c4));



Collection<String> s= new LinkedList<>();
s.add("cat");
s.add("dog");


Collection<String> d= new LinkedList<>();
d.add("mat");
d.add("good");
System.out.println(d.hashCode());
System.out.println(s.hashCode());
System.out.println(s.equals(d));


Collection<String> name= new ArrayList<>();
name.add("hp");
if(name.isEmpty()) {
	name.add("hp");
	name.add("mac");
	
}
System.out.println(name);



	}

}
