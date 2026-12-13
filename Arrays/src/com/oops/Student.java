package com.oops;



  public class Student {
	int sid;
	String sname;
	int age;
	
	
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", age=" + age + "]";
	}


	public Student(int sid, String sname, int age) {
		this.sid=sid;
		this.sname=sname;
		this.age=age;
	}

	
	
}
