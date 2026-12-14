package com.collectionsFrameworks;

import java.util.ArrayList;

public class Vcube3 {

	public static void main(String[] args) {
	ArrayList<Integer>l1= new ArrayList<>();
	ArrayList<Integer>l2= new ArrayList<>();
	l1.add(10);
	l1.add(20);
	l2.add(10);
	l2.add(20);
	System.out.println(l1==l2);
	System.out.println(l1.equals(l2));
	
	}

}
