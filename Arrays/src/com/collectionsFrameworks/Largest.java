package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.List;

public class Largest {

	public static void main(String[] args) {
		List<Integer> l= new ArrayList<>();
		l.add(10);
		l.add(9);
		l.add(6);
		l.add(40);
		l.add(5);
		l.add(20);
		
		int max= l.get(0);
		
		for(int i=0;i<l.size(); i++) {
			if(l.get(i)>max) {
				max=l.get(i);
			}
		}

		
		
		System.out.println("Largest num is:"+ max);
	}

}
