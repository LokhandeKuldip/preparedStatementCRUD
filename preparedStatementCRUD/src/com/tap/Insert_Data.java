package com.tap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Insert_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String url="jdbc:mysql://localhost:3306/tap";
		String password="Kuldip@MySQL";
		String name="root";
		
		String insert_Data="insert into student values(?,?,?,?,?)";
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values in given sequence: ");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,name,password);
			
			PreparedStatement pstmt=con.prepareStatement(insert_Data);
			System.out.println("Enter id: ");
			pstmt.setInt(1, sc.nextInt());
			System.out.println("Enter First name: ");
			pstmt.setString(2,sc.next());
			System.out.println("Enter Last name: ");
			pstmt.setString(3, sc.next());
			System.out.println("Enter Email: ");
			pstmt.setString(4, sc.next());
			System.out.println("Enter Branch :");
			pstmt.setString(5, sc.next());
			
			int rows=pstmt.executeUpdate();
			System.out.println(rows);
			
			if(rows>0) {
				System.out.println("Data is updated...!!!");
			}
				else {
					System.out.println("Failed to insert data...");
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
