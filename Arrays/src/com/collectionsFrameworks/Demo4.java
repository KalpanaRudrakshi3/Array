package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Demo4 {

	public static void main(String[] args) {
System.out.println("main method started");

Collection<Integer>c=new ArrayList<>();
c.add(10);
c.add(20);
c.add(30);
c.add(40);
c.add(50);
c.add(60);
Iterator<Integer> itr=c.iterator();
while(itr.hasNext())
{
	Integer i= itr.next();
	if( i==30){
	itr.remove();
}
}



System.out.println(c.remove(10));
System.out.println(c.removeAll(c));
System.out.println(c);



	}

}
