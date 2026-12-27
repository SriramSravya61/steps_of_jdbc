package org.jsp.createStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Type1 {

	public static void main(String[] args) {
		try {
			//Step 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Step 2
			String url="jdbc:mysql://localhost:3306/library_management_system";
			String user = "root";
			String password = "root";
			Connection connection = DriverManager.getConnection(url,user,password);
			
			//Step 3
			Statement statement = connection.createStatement();
			//Step 4
//			String sqlQuery = "INSERT INTO book VALUES(101,'JavaExpertise',12590,400,'BABU')";
//			statement.execute(sqlQuery);
			//Inserting
//			String sqlQuery = "INSERT INTO book VALUES(108,'JavaEdition1',20005,399,'Siri')";
//			statement.execute(sqlQuery);
			//Updating
//			String sqlQuery = "UPDATE book SET name='JavaAdvaned' WHERE id=108";
//			statement.execute(sqlQuery);
			//Deleting
			String sqlQuery = "DELETE FROM book WHERE id=108";
			statement.execute(sqlQuery);
			System.out.println("Query Executed");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
