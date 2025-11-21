package com.tap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/tap";
		String name="root";
		String password="Kuldip@MySQL";
		
		String deleteData="Delete from student where id=2";
		
		try {
//			1 Load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
//			2 Estabilist connection to db
			Connection con=DriverManager.getConnection(url,name,password);
			
//			3 create sql stmt
			Statement stmt=con.createStatement();
			
//			4 execute stmt
			int i=stmt.executeUpdate(deleteData);
			System.out.println(i);
			System.out.println("Data deleted succesfully...!!!");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
