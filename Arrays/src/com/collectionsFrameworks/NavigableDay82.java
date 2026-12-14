package com.collectionsFrameworks;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableDay82 {

	public static void main(String[] args) {
		NavigableSet<Integer> ns= new TreeSet<>();
		ns.add(100);
		ns.add(200);
		ns.add(300);
		ns.add(400);
		ns.add(500);
		ns.add(600);
		ns.add(700);
		ns.add(800);
		ns.add(900);
		
		
		//Returns the least element in this set greater than or equal to the given element, 
		//or null if there is no such element.
		System.out.println(ns.ceiling(509));
		System.out.println(ns.floor(450));
		System.out.println(ns.higher(600));
		System.out.println(ns.lower(500));
		System.out.println(ns.descendingIterator());
		System.out.println(ns.pollFirst());
		System.out.println(ns.pollLast());
System.out.println(ns);
	}

}
