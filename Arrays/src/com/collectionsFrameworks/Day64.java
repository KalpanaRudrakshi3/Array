package com.collectionsFrameworks;

import java.util.Stack;

public class Day64 {

	public static void main(String[] args) {
	Stack<String> s= new Stack<>();
	s.push("java");
	s.push("python");
	s.push("c");
	s.push("c++");
	s.push("mysql");
	s.push("aws");
	System.out.println(s);
	s.pop();
	
	System.out.println(s);
	
s.peek();
System.out.println(s);

if(s.empty()) {
	s.push("tv");	
}
else {
	s.push("tv+dis");
}
	System.out.println(s.search("java"));
System.out.println(s);


	}

}
