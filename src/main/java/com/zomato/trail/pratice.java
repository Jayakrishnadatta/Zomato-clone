package com.zomato.trail;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.zomato.util.DbConnector;

public class pratice {
	private static final String insert_image = "update  `restaurant` set  `image` = ?"
			+ "where `restaurantId`=?";

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		try(Connection connection = DbConnector.getConnection();
				
				PreparedStatement statement = connection.prepareStatement(insert_image);) {
				System.out.println("enter id");
				int id=scanner.nextInt();
				scanner.nextLine();
				String imagepath=scanner.nextLine();
				
				FileInputStream fileInputStream = new FileInputStream(imagepath);
				statement.setBinaryStream(1, fileInputStream);
			
			statement.setInt(2, id);
			statement.executeUpdate();
					
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
	}

}
