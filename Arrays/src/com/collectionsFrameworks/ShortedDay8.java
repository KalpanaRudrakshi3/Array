package com.collectionsFrameworks;

import java.util.SortedSet;
import java.util.TreeSet;

public class ShortedDay8 {

	public static void main(String[] args) {
	SortedSet<Integer> s= new TreeSet<>();
	s.add(10);
	s.add(20);
	s.add(30);
	s.add(40);
	s.add(50);
	s.add(60);
	s.add(70);
	
	System.out.println(s.first());
	System.out.println(s.last());
	System.out.println(s.headSet(40));
	System.out.println(s.tailSet(30));
	System.out.println(s.subSet(20,50));
	
	System.out.println(s);
	

	}

}
