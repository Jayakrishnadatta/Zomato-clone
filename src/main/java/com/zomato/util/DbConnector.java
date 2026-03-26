package com.zomato.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class DbConnector {
	private static final String URL = "jdbc:mysql://localhost:3306/zomato";
	private static final String USER = "root";
	private static final String PASSWORD = "@Datta24//";

	public static Connection getConnection()
	{
		Connection connection=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			  connection = DriverManager.getConnection(URL, USER, PASSWORD);
			 
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return connection;
		
		

		
	}
	
}
