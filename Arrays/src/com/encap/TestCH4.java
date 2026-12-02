package com.encap;

import java.io.File;
import java.io.IOException;

public class TestCH4 {

	 void main(String[] args) throws IOException {
		 System.out.println("main method started ");
		 hello();


	}

	 void hello() throws IOException {
		File f= new File("D:\\Vcube\\Html\\note\\java.txt");
		f.createNewFile();
		
		
	 }

}
