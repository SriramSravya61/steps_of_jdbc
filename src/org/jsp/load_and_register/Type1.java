package org.jsp.load_and_register;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.mysql.cj.jdbc.Driver;

public class Type1 {
	public static void main(String[] args) {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			System.out.println("Load and Register Successfully");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
}
