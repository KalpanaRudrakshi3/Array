package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Day3 {

	public static void main(String[] args) {
Collection<Integer> c= new ArrayList<>();
c.add(10);
c.add(20);
c.add(30);
c.add(40);
c.add(50);

System.out.println(c);
Iterator<Integer> itr= c.iterator();


//while(itr.hasNext()) {
//	Integer i=itr.next();
//	if(i==30) {
//		System.out.println(i);
//	}
//}op:30




while(itr.hasNext()) {
	Integer i=itr.next();
	if(i==30) {
		itr.remove();
	}
}

System.out.println(c.remove(10));
System.out.println(c.removeAll(c));
System.out.println(c);
	}

}
