package org.jsp.createStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Type3 {

	public static void main(String[] args) {
		//Step 1
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		//Step 2
			String url = "jdbc:mysql://localhost:3306/library_management_system";
			String user = "root";
			String password = "root";
			Connection connection = DriverManager.getConnection(url,user,password);
		//Step 3
			Statement statement = connection.createStatement();
		//Step 4
//			String sqlquery = "INSERT INTO user VALUES(200,'PRIYA','priya@gmail.com',1234,7993962015,'Junior Developer')";
//			System.out.println(statement.execute(sqlquery));
//			String sqlquery = "INSERT INTO user VALUES(201,'Sravya','sravs@gmail.com',0906,7993490930,'Developer')";
//			System.out.println(statement.execute(sqlquery));
//			String sqlquery = "INSERT INTO user VALUES(203,'ANJU','anju@gmail.com',2408,7330144232,'Student')";
//			System.out.println(statement.execute(sqlquery));
//			System.out.println("RECORD INSERTED");
			
			String query = "SELECT * FROM user WHERE ID=201";
			ResultSet resultSet = statement.executeQuery(query);
			while (resultSet.next()) {
				int id = resultSet.getInt(1);
				String name = resultSet.getString("name");
				String email = resultSet.getString("email");
				long number = resultSet.getLong("number");
				
				System.out.println(id);
				System.out.println(name);
				System.out.println(email);
				System.out.println(number);
			}
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
