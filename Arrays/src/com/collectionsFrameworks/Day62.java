package com.collectionsFrameworks;

//import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Day62 {

	public static void main(String[] args) {
		List<Integer>l= new CopyOnWriteArrayList<>();
		l.add(10);
		l.add(101);
		l.add(102);
		l.add(103);
		l.add(104);
		l.add(105);
		l.add(106);
		System.out.println(l);
		Iterator<Integer> itr= l.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			l.add(60);	
		}
		System.out.println(l);
	}

}
