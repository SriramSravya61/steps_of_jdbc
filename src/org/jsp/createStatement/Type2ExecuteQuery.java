package org.jsp.createStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class Type2ExecuteQuery {
	public static void main(String[] args) {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		// Step 1
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		// Step 2
			String url="jdbc:mysql://localhost:3306/library_management_system";
			String user="root";
			String password="root";
			connection = DriverManager.getConnection(url,user,password);
		// Step 3
			statement = connection.createStatement();
		// Step 4
			String query = "SELECT * FROM book";
			resultSet = statement.executeQuery(query);
			
			while (resultSet.next()) {
				int id = resultSet.getInt(1);
				String name = resultSet.getString("name");
				long cost = resultSet.getLong("cost");
				String author = resultSet.getString("author");
				System.out.println(id);
				System.out.println(name);
				System.out.println(cost);
				System.out.println(author);
				System.out.println("-------------------");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
		// Step 5
				if(resultSet != null) {
				resultSet.close();
				}
				if(statement != null) {
				statement.close();
					}
				if(connection != null) {
				connection.close();
				}
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
			}
	}

