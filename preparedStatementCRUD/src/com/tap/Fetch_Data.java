package com.tap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Fetch_Data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String url = "jdbc:mysql://localhost:3306/tap";
		String name = "root";
		String password = "Kuldip@MySQL";

		String fetch = "select * from student where branch=?";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter dept: \n");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url, name, password);

			PreparedStatement stmt = con.prepareStatement(fetch);
			stmt.setString(1, sc.next());
			ResultSet result = stmt.executeQuery();
			while (result.next()) {
				System.out.println("Id: " + result.getInt(1) + " |  Name: " + result.getString(2) + " |  Last Name: "
						+ result.getString(3) + " |  Email: " + result.getString(4) + " |  Branch: "
						+ result.getString(5));
			}
			System.out.println("Data fatched succesfully");

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
