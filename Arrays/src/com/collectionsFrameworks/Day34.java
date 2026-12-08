package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.List;

public class Day34 {

	public static void main(String[] args) {
		List<Integer>numbers= new ArrayList<>();
		System.out.println(numbers.size());
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(1,100);
		numbers.add(4,600);
		numbers.add(6,800);
		System.out.println(numbers);

	}

}
