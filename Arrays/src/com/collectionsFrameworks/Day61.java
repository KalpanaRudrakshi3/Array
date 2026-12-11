package com.collectionsFrameworks;

//import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Day61 {

	public static void main(String[] args) {
		//List<Integer> l = new ArrayList<>();
		List<Integer> l = new CopyOnWriteArrayList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		l.add(60);
		l.add(70);
		System.out.println(l);

		Iterator<Integer> itr = l.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
          l.add(80);//java.util.ConcurrentModificationException
		}
		System.out.println(l);
}

}
