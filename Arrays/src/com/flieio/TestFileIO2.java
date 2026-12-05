package com.flieio;

import java.io.File;
import java.io.IOException;

public class TestFileIO2 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f= new File("D:\\Vcube\\Html\\hello3.txt");
		System.out.println(f.getAbsolutePath());
		System.out.println(f.getCanonicalPath());
		System.out.println(f.getAbsoluteFile());
		System.out.println(f.getCanonicalFile());
		System.out.println(f.getFreeSpace());
		System.out.println(f.getTotalSpace());
		System.out.println(f.getUsableSpace());
		
		
		
		if(!f.exists()) {
			f.createNewFile();
		System.out.println("file created");
		
		}
		else {
			System.out.println("the same file is already existed");
		}
System.out.println("main method ended");
	}

}
