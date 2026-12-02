package com.encap;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employe implements Serializable{
	
	private static final long serialVersionUID = 1L;
	String username= "rohit";
 transient	String password="rohit123";
}

public class TestIOse2 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method sarted");

		Employe emp= new Employe();
		File f= new File("D:\\Vcube\\Html\\Employe.ser");
		 
		FileOutputStream fos= new FileOutputStream(f);
		try (ObjectOutputStream oos = new ObjectOutputStream(fos)) {
			oos.writeObject(emp);
		}
	}

}
