package com.collectionsFrameworks;

import java.util.ArrayList;

public class Vcube {

	public static void main(String[] args) {
	ArrayList<Integer>l= new ArrayList<>();
	l.add(2);
	l.add(4);
	l.add(6);
	l.add(8);
	for(int i=0; i<l.size();i++) {
		l.set(i,l.get(i)+1);
		
	}
	System.out.println(l);
	
	}

}
