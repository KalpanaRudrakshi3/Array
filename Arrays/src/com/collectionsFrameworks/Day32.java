package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;

public class Day32 {

    public static void main(String[] args) {

        Collection<String> fruits = new ArrayList<>();

        fruits.add("apple");
        fruits.add("mango");
        fruits.add("banana");

        System.out.println(fruits);

        Collection<String> vegetables = new ArrayList<>();

        vegetables.add("banana");
        vegetables.add("tomato");
        vegetables.add("potato");
        System.out.println( vegetables.size());
//        
//       Object[] fruitsArray=fruits.toArray();
//       for(Object obj:fruitsArray) {
//    	   System.out.println(obj);
//       }
       
       
       
       String[] arr=   vegetables.toArray(new String[0]);
       for(String s:arr) {
    	   System.out.println(s);
       }

//        System.out.println(vegetables);
//
//        System.out.println(fruits.retainAll(vegetables));
//
//        System.out.println(fruits);
    }
}