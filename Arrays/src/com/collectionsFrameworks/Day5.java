package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.List;

public class Day5 {

	public static void main(String[] args) {
	List<Integer> c= new ArrayList<>();
	c.add(10);
	c.add(20);
	c.add(30);
	c.add(40);
	c.add(50);
	c.add(60);
	c.add(10);
	c.add(20);
	
	 for (int i = 0; i < c.size(); i++) {

         int count = 0;

         // Checking previous elements to avoid duplicates
         if (c.indexOf(c.get(i)) == i) {

             for (int j = 0; j < c.size(); j++) {

                 if (c.get(i).equals(c.get(j))) {
                     count++;
                 }
             }

             System.out.println(c .get(i) + " = " + count);
         }
     }

	}

}
