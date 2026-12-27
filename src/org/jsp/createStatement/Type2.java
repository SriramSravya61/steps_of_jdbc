package org.jsp.createStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Type2 {

	public static void main(String[] args) {
		try {
			// Step 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Step 2
			String url="jdbc:mysql://localhost:3306/library_management_system";
			String user = "root";
			String password = "root";
			Connection connection = DriverManager.getConnection(url,user,password);
			// Step 3
			Statement statement = connection.createStatement();
			// Step 4
			Scanner sc =  new Scanner(System.in);
			String sqlQuery = "INSERT INTO books VALUES(111,'Springboot',480,700,'SAI PRIYA')";
			System.out.println(statement.executeUpdate(sqlQuery));
			} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//
	}

}
