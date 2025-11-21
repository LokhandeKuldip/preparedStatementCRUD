package com.tap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class update_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/tap";
		String name="root";
		String pass="Kuldip@MySQL";
		
		String updateQuery="update student set firstnam='Varad' where id=2";
		
		try {
//			1 Load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
//			2 Estabilish the connection to db
			Connection con=DriverManager.getConnection(url, name,pass);
			
//			3 Create sql stmt
			Statement stmt=con.createStatement();
			
//			4 Execute sql Statement
			int i=stmt.executeUpdate(updateQuery);
			
//			5 Process the result
			System.out.println(i);
			System.out.println("data updated succesfully...!!!");
			
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
