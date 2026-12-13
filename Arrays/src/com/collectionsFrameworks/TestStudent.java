package com.collectionsFrameworks;

import java.util.ArrayList;
import java.util.List;

import com.oops.Student;

public class TestStudent {

	public static void main(String[] args) {
		Student s1= new Student(1,"kalpana", 23);
		Student s2= new Student(2,"rohit", 22);
		Student s3= new Student(3,"ravi", 24);
		Student s4= new Student(6,"paddu", 25);
		Student s5= new Student(9,"pavan", 26);
		Student s6= new Student(4,"radhika", 27);
	
		
		//System.out.println(s1);
		
		List<Student> li= new  ArrayList<>();
		li.add(s1);
		li.add(s2);
		li.add(s3);
		li.add(s4);
		li.add(s5);
		li.add(s6);
		//System.out.println(li);
		
		for(Student st:li) {
			System.out.println(st);
		}
			
		
	}

}
