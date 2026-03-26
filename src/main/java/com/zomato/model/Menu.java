package com.zomato.model;

public class Menu {
	private int menuId;
	private String itemName;
	private String description;
	private float price;
	private String category;
	private boolean isAvailable;
	private int restaurantId;
	private String image;
	
	public Menu(int menuId,String itemName,String description,float price,String category,boolean isAvailable,int restaurantId  )
	{
		this.menuId=menuId;
		this.itemName=itemName;
		this.description=description;
		this.price=price;
		this.category=category;
		this.isAvailable=isAvailable;
		this.restaurantId=restaurantId;
	}
	
	
	public Menu(String itemName, String description, float price, String category, boolean isAvailable,
			int restaurantId, String image) {
		super();
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.category = category;
		this.isAvailable = isAvailable;
		this.restaurantId = restaurantId;
		this.image = image;
	}


	public Menu(String itemName, String description, float price, String category, boolean isAvailable,
			int restaurantId) {
		super();
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.category = category;
		this.isAvailable = isAvailable;
		this.restaurantId = restaurantId;
	}
	

	public int getMenuId()
	{
		return menuId;
	}
	public void setMenuId(int menuId)
	{
		this.menuId=menuId;
	}
	public String getItemName()
	{
		return itemName;
	}
	public void setItemName(String itemName)
	{
		this.itemName=itemName;
	}
	public String getDescription()
	{
		return description;
	}
	public void setDescription(String description)
	{
		this.description=description;
	}
	public float getPrice()
	{
		return price;
	}
	public void setPrice(float price)
	{
		this.price=price;
	}
	public String getCategory()
	{
		return category;
	}
	public void setCategory(String category)
	{
		this.category=category;
	}
	public boolean getIsAvailable()
	{
		return isAvailable;
	}
	public void setIsAvailable(boolean isAvailable)
	{
		this.isAvailable=isAvailable;
	}
	public int getRestaurantId()
	{
		return restaurantId;
	}
	public void setRestaurantId(int restaurantId)
	{
		this.restaurantId=restaurantId;
	}
	

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", itemName=" + itemName + ", description=" + description + ", price=" + price
				+ ", category=" + category + ", isAvailable=" + isAvailable + ", restaurantId=" + restaurantId
				+ ", image=" + image + "]";
	}

	

}
