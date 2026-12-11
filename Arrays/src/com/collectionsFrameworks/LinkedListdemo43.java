package com.collectionsFrameworks;

import java.util.LinkedList;
import java.util.List;

public class LinkedListdemo43 {

	

	public static void main(String[] args) {
		List<String> l= new LinkedList<>();
		l.add("apple");
		l.add("banana");
		l.add("guva");
		l.add("papaya");
		l.add("orange");
		l.add("mango");
		l.add("pineapple");
		
		System.out.println(l);
		
		List<String> l2=l.subList(2,4);
		System.out.println(l2);
		l2.add("rohit");
        System.out.println(l2);
        System.out.println(l);
		

	}

}






//out:[apple, banana, guva, papaya, orange, mango, pineapple]
//[guva, papaya]
//[guva, papaya, rohit]
//[apple, banana, guva, papaya, rohit, orange, mango, pineapple]
