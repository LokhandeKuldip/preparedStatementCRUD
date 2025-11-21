package com.tap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Delete_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String url = "jdbc:mysql://localhost:3306/tap";
		String name = "root";
		String pass = "Kuldip@MySQL";

		String delete_Query = "Delete from student where id=?";

		Scanner sc = new Scanner(System.in);

		boolean deleted = false;

		try {
			while (!deleted) {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con = DriverManager.getConnection(url, name, pass);
				PreparedStatement pstmt = con.prepareStatement(delete_Query);

				System.out.println("Enter id: ");
				pstmt.setInt(1, sc.nextInt());

				int rows = pstmt.executeUpdate();
				System.out.println(rows);
			
				if (rows > 0) {
					System.out.println("Data deleted succesfully...!!!");
				} else {
					System.out.println("ID not found! Please enter valid ID");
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
