package com.encap;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;


//
public class TestCh2 {
//25/11/26
	public static void main(String[] args) throws IOException, InterruptedException {
		
	File f = new File("D:\\Vcube\\Html\\vcube.txt");
		
		FileReader fr = new FileReader(f);
		
		 int i=fr.read();//Reads a single character
//		 System.out.println((char)i);
		 
		 while(i !=-1) {
			 System.out.print((char)i);
			 Thread.sleep(200);
			 i= fr.read();
		 }

	}

}
