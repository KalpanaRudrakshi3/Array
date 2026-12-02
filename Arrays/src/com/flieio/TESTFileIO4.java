package com.flieio;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TESTFileIO4 {

	public static void main(String[] args) throws IOException, InterruptedException {
		File f1= new File("D:\\Vcube\\Html\\note\\hello.txt");
		FileReader fr = new FileReader(f1);
		
		
		try (BufferedReader br = new BufferedReader(fr)) {
			String line=br.readLine();
			 while(line!= null) {
				 System.out.println(line);
				 line= br.readLine();
				 
			 }
		}
			
		
//		int i=fr.read();
//		while(i !=-1) {
//			System.out.print((char)i);
//			Thread.sleep(100);
//			i=fr.read();
//			
//			
//		}
		
		
		
		
	}

}
