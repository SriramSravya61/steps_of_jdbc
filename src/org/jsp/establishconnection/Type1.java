package org.jsp.establishconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Type1 {

	public static void main(String[] args) {
		try {
			//Step 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Step 2
			String url = "jdbc:mysql://localhost:3306/yourx?user=root&password=root";
			try {
				Connection connection = DriverManager.getConnection(url);
				System.out.println("Connection Successful");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	}

}
