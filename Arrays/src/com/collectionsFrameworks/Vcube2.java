package com.collectionsFrameworks;

import java.util.ArrayList;

public class Vcube2 {

	public static void main(String[] args) {
		ArrayList<String>l= new ArrayList<>();
		l.add("java");
		l.add("sql");
		l.add("html");
		l.add(1,"spring");
		l.remove(2);
	System.out.println(l);

	}

}
