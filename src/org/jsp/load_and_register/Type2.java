package org.jsp.load_and_register;

public class Type2 {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Load and Register successfully");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	}

}
