package com.tap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/tap";
		String username="root";
		String pass="Kuldip@MySQL";
		
		
		String insert_Query= "insert into student values(3,'Kuldip','Lokhande','k@gmail.com','CSE')";
		
		try {
//			1 Load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
//			2 Estabilish connection to db
			Connection con=DriverManager.getConnection(url,username,pass);
			
//			3 Create sql statement
			Statement stmt=con.createStatement();
			
//			4 Execute sql stmt
			int i=stmt.executeUpdate(insert_Query);
			
//			5 Process the result
			System.out.println(i);
			System.out.println("Data added Succesfully....|||||");
			
			
			
			
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
