package com.flieio;

import java.io.File;
import java.io.IOException;

public class Fileio3 {

	public static void main(String[] args) throws IOException {
		
		File f1= new File("D:\\Vcube\\Html\\note");
		f1.mkdir();
		
		
		File f2= new File(f1, "hello.txt");
		f2.createNewFile();
		System.out.println("______________________________");

File f= new File("C:\\Users\\navee\\OneDrive\\Pictures");
int count=0;

String[] names =f.list();
             for(String name: names) {
            	 System.out.println(name);
				 count++; 
             }

System.out.println("the total files from a folder:" + count);
	}

}
