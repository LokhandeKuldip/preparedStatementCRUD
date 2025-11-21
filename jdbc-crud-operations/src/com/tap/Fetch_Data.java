package com.tap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Fetch_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("'Welcome to JDBC");
		

		String url="jdbc:mysql://localhost:3306/tap";
		String name="root";
		String password="Kuldip@MySQL";
		
		
//			Load The Driver
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				
//				Estabilish The connection
				Connection con=DriverManager.getConnection(url,name,password);
				
//				Create SQL Statement
				Statement stmt=con.createStatement();
				
//				Execute statement
				
				ResultSet res=stmt.executeQuery("Select * from student");
				
//				Process the result
				while(res.next()) {
					System.out.println("Id: " + res.getInt(1) +
			                   " | Name: " + res.getString(2) +
			                   " | LastName: " + res.getString(3) +
			                   " | Email: " + res.getString(4) +
			                   " | Branch: " + res.getString(5));
				}
				
				
				
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		
		
	}

}
