package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Day41 {

	public static void main(String[] args) {
	List<Integer>c= new ArrayList<>();
	c.add(1);
	c.add(2);
	c.add(3);
	c.add(1,10);
	c.add(4);
	c.add(5,400);
	c.add(6,600);
	System.out.println(c);
	
	System.out.println();
	System.out.println(c.get(5));//5th index value vastundii
	//for loop
	for(int i=0;i<c.size();i++) {//array la values vastaii
		System.out.println(c.get(i));
	}

	
	
	
	//for each
	for(int n:c) {
		System.out.println(c);
	}
//	        [1, 10, 2, 3, 4, 400, 600]
//			[1, 10, 2, 3, 4, 400, 600]
//			[1, 10, 2, 3, 4, 400, 600]
//			[1, 10, 2, 3, 4, 400, 600]
//			[1, 10, 2, 3, 4, 400, 600]
//			[1, 10, 2, 3, 4, 400, 600]
//			[1, 10, 2, 3, 4, 400, 600]
	
	Iterator<Integer> itr=c.iterator();//array la vastii values
	while(itr.hasNext()) {
		System.out.println(itr.next());
	}
	
	
	}

}
