package com.zomato.daoimple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.zomato.dao.UserDao;
import com.zomato.model.User;
import com.zomato.util.DbConnector;

public class UserDaoImple implements UserDao {

	private static final String ADD_USERS = "insert into `users`(`name`,`email`,`password`,`phoneNum`,`createdTime`,`address`,`role`)"
			+"values(?,?,?,?,?,?,?)";
	private static final String GET_USER = "select * from `users` where `email`=?";
	private static final String DELETE_USER = "delete from `users` where `userId`=?";
	private static final String UPDATE_USER = "update `users` set `name`=?, `email`=?, `password`=?, `phoneNum`=?, `address`=? "
			+ "where `userId`=?";
	private static final String GET_ALL_USERS = "select * from `users` ";

	@Override
	public int addUserDao(User user) {
		Connection connection = DbConnector.getConnection();
		int executeUpdate=0;
		try {
			PreparedStatement statement = connection.prepareStatement(ADD_USERS);
			statement.setString(1, user.getName());
			statement.setString(2, user.getEmail());
			statement.setString(3, user.getPassword());
			statement.setString(4, user.getPhoneNum());
			statement.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			statement.setString(6, user.getAddress());
			statement.setString(7, user.getRole());
			executeUpdate = statement.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public User getUserDao(String email) {
		Connection connection = DbConnector.getConnection();
		User user=null;
		try {
			PreparedStatement statement = connection.prepareStatement(GET_USER);
			statement.setString(1, email);
			ResultSet executeQuery = statement.executeQuery();
			while(executeQuery.next())
			{
				int userId = executeQuery.getInt("userId");
				String name=executeQuery.getString("name");
				email =executeQuery.getString("email");
				String password=executeQuery.getString("password");
				String phonenum=executeQuery.getString("phoneNum");
				Timestamp createdTime=executeQuery.getTimestamp("createdTime");
				String address=executeQuery.getString("address");
				String role=executeQuery.getString("role");

				user=new User(name,email,password,phonenum,createdTime,address,role);
				user.setUserId(userId);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return user;
	}

	@Override
	public void deleteUserDao(int userId) {
		try {
			Connection connection=DbConnector.getConnection();
			PreparedStatement statement=connection.prepareStatement(DELETE_USER);
			statement.setInt(1,userId);
			statement.executeUpdate();

		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public User updateUserDao(User user) {
		try {
			Connection connection = DbConnector.getConnection();
			PreparedStatement statement=connection.prepareStatement(UPDATE_USER);
			statement.setString(1,user.getName());
			statement.setString(2,user.getEmail());
			statement.setString(3,user.getPassword());
			statement.setString(4,user.getPhoneNum());
			statement.setString(5,user.getAddress());
			statement.setInt(6, user.getUserId());
			statement.executeUpdate();

		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

		return user;
	}

	@Override
	public List<User> getAllUserDao() {

		ArrayList<User> user=new ArrayList<User>();

		try {
			Connection connection=DbConnector.getConnection();
			Statement statement = connection.createStatement();
			ResultSet execute = statement.executeQuery(GET_ALL_USERS);
			while(execute.next())
			{
				User users=new User(
						execute.getString("name"),
						execute.getString("email"),
						execute.getString("phoneNum"),
						execute.getString("address")
						);

				user.add(users);


			}





		} catch (SQLException e) {
			e.printStackTrace();
		}

		return user;
	}

}
