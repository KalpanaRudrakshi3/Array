package com.flieio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TestDemo5IO {

	public static void main(String[] args) throws IOException {
	System.out.println("main method started");
	
	
	try (FileWriter fw = new FileWriter("D:\\Vcube\\Html\\note\\amma1.txt")) {
		BufferedWriter bw= new BufferedWriter(fw);
		
		bw.write(40);
		bw.newLine();
		bw.write('A');
		bw.newLine();
		bw.write('B');
		bw.flush();
		
		PrintWriter pw= new PrintWriter("D:\\Vcube\\Html\\note\\amma3.txt");
				pw.println("hello");
				pw.println("hello good mrng");
		pw.flush();
		
		
//		fw.write('A');	
//		fw.write('\n');
//		fw.write(65);
//		fw.write("java is Simple");
//		fw.flush();
	}

	
	

	
	
	

	}

}
