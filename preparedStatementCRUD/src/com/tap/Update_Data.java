package com.tap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Update_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/tap";
		String name = "root";
		String pass = "Kuldip@MySQL";

		String update_Query = "update student set firstname=?,lastname=?,email=?,branch=? where id=?";

		Scanner sc = new Scanner(System.in);
		boolean updated = false;

		try {

			while (!updated) {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con = DriverManager.getConnection(url, name, pass);
				PreparedStatement pstmt = con.prepareStatement(update_Query);
				System.out.println("Enter id you want to update data: ");
				pstmt.setInt(5, sc.nextInt());
				System.out.println("Enter first name: ");
				pstmt.setString(1, sc.next());
				System.out.println("Enter last name: ");
				pstmt.setString(2, sc.next());
				System.out.println("Enter Email: ");
				pstmt.setString(3, sc.next());
				System.out.println("Enter Branch: ");
				pstmt.setString(4, sc.next());

				int rows = pstmt.executeUpdate();
				System.out.println(rows);

				if (rows > 0) {
					System.out.println("Data updated succesfully...!!!");
				} else {
					System.out.println("Failed to update data / ID not found");
				}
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
