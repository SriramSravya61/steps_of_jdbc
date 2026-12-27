package org.jsp.createStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Type3PreapareStatement {

	public static void main(String[] args) {
		// Step 1
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		// Step 2
			String url="jdbc:mysql://localhost:3306/library_management_system";
			String user = "root";
			String password = "root";
			Connection connection = DriverManager.getConnection(url,user,password);
		// Step 3
			// Inserting
//			String query = "INSERT INTO users VALUES(?,?,?,?,?,?)";
//			PreparedStatement preparedStatement = connection.prepareStatement(query);
//			preparedStatement.setInt(1, 1);
//			preparedStatement.setString(2, "Ram");
//			preparedStatement.setString(3,"ram@gmail.com");
//			preparedStatement.setString(4, "ram@1234");
//			preparedStatement.setLong(5, 9876543212L);
//			preparedStatement.setString(6, "Admin");
//			
//			preparedStatement.executeUpdate();
//			System.out.println("Query 1 Executed");
//			
//			preparedStatement.setInt(1, 2);
//			preparedStatement.setString(2, "Sita");
//			preparedStatement.setString(3,"sita@gmail.com");
//			preparedStatement.setString(4, "sita@1234");
//			preparedStatement.setLong(5, 9876712212L);
//			preparedStatement.setString(6, "Student");
//			
//			preparedStatement.executeUpdate();
//			System.out.println("Query 2 Executed");
			
//			preparedStatement.setInt(1, 3);
//			preparedStatement.setString(2, "Laksh");
//			preparedStatement.setString(3,"laksh@gmail.com");
//			preparedStatement.setString(4, "Laksh@1234");
//			preparedStatement.setLong(5, 9216543212L);
//			preparedStatement.setString(6, "Admin");
//			
//			preparedStatement.executeUpdate();
//			System.out.println("Query 3 Executed");
			
			// Updating
//			String query = "UPDATE users SET password=? WHERE uid=?";
//			PreparedStatement preparedStatement = connection.prepareStatement(query);
//			preparedStatement.setString(1, "laksh@123");// 1 defines the ? in the update statement
//			preparedStatement.setInt(2, 3); // 2 defines the 2nd ? , and 3 defines laksh uid
//			preparedStatement.executeUpdate();
//			System.out.println("Record Updated");
			
			// Deleting

			String query = "DELETE FROM users WHERE uid=?";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, 3);
			preparedStatement.executeUpdate();
			System.out.println("Record Deleted");
			
		} catch (ClassNotFoundException e) {			
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
