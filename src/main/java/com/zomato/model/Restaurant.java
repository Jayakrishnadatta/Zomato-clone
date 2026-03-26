package com.zomato.model;


import java.sql.Timestamp;

public class Restaurant {
	private int restaurantId;
	private String name;
	private String description;
	private String phoneNumber;
	private String address;
	private String isOpen;
	private float rating;
	private int ownerId;
	private Timestamp createdAt;
	private String image;
	

	


    
	public Restaurant(String name, String description, String phoneNumber, String address, String isOpen, float rating,
			Timestamp createdAt, String image) {
		super();
		this.name = name;
		this.description = description;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.isOpen = isOpen;
		this.rating = rating;
		this.createdAt = createdAt;
		this.image = image;
	}
	



	public Restaurant(String name, String description, String phoneNumber, String address, String isOpen, float rating,
			int ownerId) {
		super();
		this.name = name;
		this.description = description;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.isOpen = isOpen;
		this.rating = rating;
		this.ownerId = ownerId;
	}




	public Restaurant(String name, String description, String phoneNumber, String address,	 String isOpen,
			float rating, String image) {
		this.name = name;
		this.description = description;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.isOpen = isOpen;
		this.rating = rating;
		this.image = image;
	}




	



	public String getImage() {
		return image;
	}



	public void setImage(String image) {
		this.image = image;
	}



	public void setRestaurantId(int restaurantId)
	{
		this.restaurantId=restaurantId;
	}
	public int getRestaurantId()
	{
		return restaurantId;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setDescription(String description)
	{
		this.description=description;
	}
	public String getDescription()
	{
		return description;
	}
	public void setPhoneNumber(String phoneNumber)
	{
		this.phoneNumber=phoneNumber;
	}
	public String getPhoneNumber()
	{
		return phoneNumber;
	}
	public void setRating(float rating)
	{
		this.rating=rating;
	}
	public float getRating()
	{
		return rating;
	}
	
	public String getIsOpen() {
		return isOpen;
	}



	public void setIsOpen(String isOpen) {
		this.isOpen = isOpen;
	}



	public void setOwnerId(int ownerId)
	{
		this.ownerId=ownerId;
	}
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	public int getOwnerId()
	{
		return ownerId;
	}
	public void setCreatedAt(Timestamp createdAt)
	{
		this.createdAt=createdAt;
	}
	public Timestamp getCreatedAt()
	{
		return createdAt;
	}




	@Override
	public String toString() {
		return "Restaurant [restaurantId=" + restaurantId + ", name=" + name + ", description=" + description
				+ ", phoneNumber=" + phoneNumber + ", address=" + address + ", isOpen=" + isOpen + ", rating=" + rating
				+ ", ownerId=" + ownerId + ", createdAt=" + createdAt + ", image=" + image + "]";
	}
	

}
