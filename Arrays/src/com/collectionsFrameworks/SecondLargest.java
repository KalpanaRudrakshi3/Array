package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.List;

public class SecondLargest {

	public static void main(String[] args) {
		List<Integer> l= new ArrayList<>();
l.add(10);
l.add(9);
l.add(6);
l.add(40);
l.add(5);
l.add(20);

int max= Integer.MAX_VALUE;
int Second= Integer.MIN_VALUE;

for(int i=0; i<l.size(); i++) {
	int num=l.get(i);
	if(num>max) {
		Second= max;
		max=num;
	}
	else if(num>Second && num< max) {
		Second= num;
	}
	
}
System.out.println("Second Largest Num:"+Second);
	}

}
