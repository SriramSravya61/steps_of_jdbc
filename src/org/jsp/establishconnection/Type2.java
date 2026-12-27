package org.jsp.establishconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Type2 {
	public static void main(String[] args) {
		//Step 1
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		//Step 2
			String url = "jdbc:mysql://localhost:3306/yourx";
			String user = "root";
			String password = "root";
				Connection connection = DriverManager.getConnection(url,user,password);
				System.out.println("Connection Successful");
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}

