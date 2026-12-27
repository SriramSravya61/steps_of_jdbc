package org.jsp.createStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Type1ExecuteUpdate {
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
			//Inserting
//			String sqlQuery = "INSERT INTO book VALUES(108,'SqlExpertise',360,50,'SUBBU')";
//			System.out.println(statement.executeUpdate(sqlQuery));	
//			String sqlQuery = "INSERT INTO book VALUES(109,'React',390,100,'Arya')";
//			System.out.println(statement.executeUpdate(sqlQuery));
			
			//Updating
//			String sqlQuery = "UPDATE book SET name='WebTechnologies' WHERE id=108";
//			System.out.println(statement.executeUpdate(sqlQuery));	
			String sqlQuery = "UPDATE book SET author='ARYA' WHERE id=109";
			System.out.println(statement.executeUpdate(sqlQuery));
			
			//Deleting
//			String sqlQuery = "DELETE FROM book WHERE id=102";
//			System.out.println(statement.executeUpdate(sqlQuery));	

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
