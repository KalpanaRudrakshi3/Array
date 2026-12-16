package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Arrays;
//import java.util.Collections;

public class Vcube4 {

	public static void main(String[] args) {
	ArrayList<Integer> l1= new ArrayList<>(Arrays.asList(1,3,5));
	ArrayList<Integer> l2= new ArrayList<>(Arrays.asList(2,4,6));
	ArrayList<Integer> m = new ArrayList<>();
	m.addAll(l1);
	m.addAll(l2);
 //Collections.sort(m);
	
	for(int i=0; i<l1.size()-1; i++) {
		
		for(int j=1; j<l1.size()-1-i; i++) {
		
	if(l1.get(i)>l1.get(i+1)) {
		int temp=l1.get(i+1);
		l1.set(j,l1.get(j));
		l1.set(i, temp);
		
	}
		
	}
	}
	
System.out.println(m);
	System.out.println(l1.equals(l2));
	}

}
