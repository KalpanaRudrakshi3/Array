package com.encap;

import java.io.File;
import java.io.IOException;

public class FileCreated30 {

	public static void main(String[] args) throws IOException {
		
		File f= new File("D:\\Vcube\\Html\\java.txt");
		 boolean status = f.createNewFile();
		 if(status)
			 System.out.println("file created ");
		 else
			 System.out.println("something went wrong");
		 System.out.println("main method ended");
		 
		 
		 
		 
		 
				
	}

}
