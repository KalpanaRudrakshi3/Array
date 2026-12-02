 package com.encap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestCh3 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("main metode started");
		
		
		//step 1: Load the driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
	//step 2: Establish the Connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch767", "root","root" );
		
		
Statement st= con.createStatement();
		String sql="select * from student";
		ResultSet rs= st.executeQuery(sql);
		
		
		while(rs.next()) {
			System.out.println(rs.getString(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			System.out.println(rs.getString(4));
			
			System.out.println("-------------------------------------");
		}
		
	}

}
