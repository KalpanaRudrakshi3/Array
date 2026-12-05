package com.flieio;

import java.io.File;
import java.io.IOException;

public class TestFileio12 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f= new File("D:\\Vcube\\Html\\hello.txt");
	boolean status=	f.createNewFile();
	System.out.println(f.canExecute());
	System.out.println(f.canRead());
	System.out.println(f.canWrite());
	if(status) {
		System.out.println("file as be created sucessfully");	
	}else {
		System.out.println("something went wrong");
	} 
	f.delete();
		System.out.println("main method ended");
	
	}

}
