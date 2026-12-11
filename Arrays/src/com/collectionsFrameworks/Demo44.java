package com.collectionsFrameworks;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class Demo44 {

	public static void main(String[] args) {
	List<Integer> l= new LinkedList<>();
	l.add(10);
	l.add(20);
	l.add(30);
	l.add(40);
	l.add(50);
	l.add(60);
	System.out.println(l);
	l.sort(Comparator.reverseOrder());
	System.out.println(l);

	l.sort(Comparator.naturalOrder());
	System.out.println(l);
	}

}



//output:[10, 20, 30, 40, 50, 60]
//		[60, 50, 40, 30, 20, 10]
//		[10, 20, 30, 40, 50, 60]