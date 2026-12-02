package com.oops;

//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
import java.sql.SQLException;
//import java.sql.Statement;

public class TestAnimal {


	public static void main(String[] args) throws SQLException {

        System.out.println("Welcome to animal park"+ Animal.orgName);
     
//	   Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch77","root","root");
//         Statement stmt =con.createStatement();
//         ResultSet rs= stmt.executeQuery("select * from employee");
//        
//         while(rs.next()) {
//        	 System.out.println(rs.getInt(1));
//         }
        
        System.out.println("Cat info");

        //up-casting is the process of abstraction
        Animal c = new Cat();

        c.sound();
        c.eat();
        c.walk();
        c.run();
        c.sleep();
       // in interface static methods, we can't call by using reference variable
        //This static method of interface animal can only be accessed as Animal.breath
        //we can use interface name only.
        //c.breath();
        Animal.breath();
        
        Animal d = new Dog();

        d.sound();
        d.eat();
        d.walk();
        d.run();
        d.sleep();
        Animal m = new Monkey();

        m.sound();
        m.eat();
        m.walk();
        m.run();
        m.sleep();
    }
}