package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.List;

public class Day6 {
 
	public static void main(String[] args) {
	List<Integer> l=new ArrayList<>();
	l.add(1);
	l.add(2);
	l.add(4);
	l.add(5);
	l.add(6);
	System.out.println(l);
	
	  System.out.println("ArrayList: " + l);

      System.out.println("Missing Numbers:");

      for (int i = 1; i <= (l.size()); i++) {

          if (!l.contains(i)) {
              System.out.println(i);
          }
      }
  }
	
	
	

}
