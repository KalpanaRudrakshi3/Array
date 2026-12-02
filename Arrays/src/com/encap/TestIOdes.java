package com.encap;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestIOdes {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
System.out.println("maim method started");

File f = new File("D:\\Vcube\\Html\\Employe.ser");
FileInputStream fis= new FileInputStream(f);
ObjectInputStream osi = new ObjectInputStream(fis);

Employe emp = (Employe) osi.readObject();

System.out.println(emp.username);
System.out.println(emp.password);

System.out.println("maim method end");

	}

}
