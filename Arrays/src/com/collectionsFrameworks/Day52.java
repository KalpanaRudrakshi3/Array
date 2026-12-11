package com.collectionsFrameworks;

import java.util.Enumeration;
import java.util.Vector;

public class Day52 {

	public static void main(String[] args) {
		Vector<Integer> v= new Vector<>();
		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		v.addElement(40);
		v.addElement(50);
		v.addElement(60);
		System.out.println(v);
		
//		for(Integer i:v) {
//			System.out.println(i);
//		}
//		
		Enumeration<Integer>en= v.elements();
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}
		
	}

}
//output:[10, 20, 30, 40, 50, 60]
//		10
//		20
//		30
//		40
//		50
//		60
