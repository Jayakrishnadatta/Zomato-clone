package com.zomato.dao;


import java.util.List;

import com.zomato.model.User;

public interface UserDao {
	public int addUserDao(User user);
	public User getUserDao(String email);
	public void deleteUserDao(int userId);
	public User updateUserDao(User user);
	public List<User> getAllUserDao();
	

}
