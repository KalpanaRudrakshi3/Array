package com.encap;

public class This {
	public static void main (String[] args) {
		
	
	System.out.println("main method started");
		try {
			System.out.println("in try");
			
	//System.out.println(10/0);				
		//System.out.println(10/2);
////			
		System.exit(0);
//			
		}
		catch(Exception e){
			System.out.println("in catch");
			System.err.println(e.getMessage());
		}
		finally {
			System.out.println("in finally");
		}
	}

}


