package com.encap;

import java.io.File;
import java.io.IOException;

public class Testchecked {
//25/11/26
	public static void main(String[] args) throws IOException {
	System.out.println("main method started");
	
	
	//File f = new File("c:\\Vcube\\Html\\vcube.txt"); (wrong path vala)
//	main method started
//	java.io.IOException: The system cannot find the path specified
//		at java.base/java.io.WinNTFileSystem.createFileExclusively0(Native Method)
//	main method ended 
//		at java.base/java.io.WinNTFileSystem.createFileExclusively(WinNTFileSystem.java:542)
//		at java.base/java.io.File.createNewFile(File.java:949)
//		at com.encap.Testchecked.main(Testchecked.java:13)

	File f = new File("D :\\Vcube\\Html\\vcube.txt");
	
		boolean status=f.createNewFile();
		if(status)
			System.out.println("file has be created sucessfully");
		else
			System.out.println("something went wrong");
		
	
System.out.println("main method ended ");
	}

}


// output:main method started
//Exception in thread "main" java.io.IOException: The system cannot find the path specified
//at java.base/java.io.WinNTFileSystem.createFileExclusively0(Native Method)
//at java.base/java.io.WinNTFileSystem.createFileExclusively(WinNTFileSystem.java:542)
//at java.base/java.io.File.createNewFile(File.java:949)
//at com.encap.Testchecked.main(Testchecked.java:23)


// with try and catch output:main method started
//file has be created sucessfully
//main method ended
