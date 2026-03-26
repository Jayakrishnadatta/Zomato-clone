package com.zomato.model;

import java.sql.Timestamp;

 public class User {
	private int userId;
	private String name;
	private String email;
	private String password;
	private String phoneNum;
	private Timestamp createdTime;
	private String address;
	private String role; 
	
	public User(int userId, String name, String email, String password, String phoneNum, Timestamp createdTime, String address, String role) {
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.phoneNum = phoneNum;
		this.createdTime = createdTime;
		this.address = address;
		this.role = role;
	}

	public User(String name,String email,String password,String phoneNum,Timestamp createdTime,String address,String role) {
		this.name=name;
		this.email=email;
		this.password=password;
		this.phoneNum=phoneNum;
		this.createdTime=createdTime;
		this.address=address;
		this.role=role;
	}
	
	
	public User(String name, String email, String password, String phoneNum, String address, String role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phoneNum = phoneNum;
		this.address = address;
		this.role = role;
	}


	public User(String name, String email, String password, String phoneNum, String role) {
		super();
		
		this.name = name;
		this.email = email;
		this.password = password;
		this.phoneNum = phoneNum;
		this.role = role;
	}

	public User(String name, String email, String phoneNum, String address) {
			this.name=name;
			this.email=email;
			this.phoneNum=phoneNum;
			this.address=address;
	}

	public void setRole(String role)
	{
		this.role=role;
	}
	public String getRole()
	{
		return role;
	}
	public int getUserId()
	{
		return userId;
	}
	
	public void setUserId(int userId)
	{
		this.userId = userId;
	}
	
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setEmail(String email)
	{
		this.email=email;
	}
	public String getEmail()
	{
		return email;
	}
	
	public void setPassword(String password)
	{
		this.password=password;
	}
	public String getPassword()
	{
		return password;
	}
	public void setPhoneNum(String phoneNum)
	{
		this.phoneNum=phoneNum;
	}
	public String getPhoneNum()
	{
		return phoneNum;
	}
	
	public void setCreatedTime(Timestamp createdTime)
	{
		this.createdTime=createdTime;
	}
	public Timestamp getCreatedTime()
	{
		return createdTime;
	}
	
	
	public void setAddress(String address)
	{
		this.address=address;
	}
	public String getAddress()
	{
		return address;
	}
	@Override
	public String toString() {
		return 
				userId+ " "+name+" "+email+" "+password+" "+phoneNum+" "+createdTime+" "+address;
	}

}



