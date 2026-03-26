package com.zomato.model;

public class CartItems {
	private int menuId;
	private String name;
	private int quantity;
	private float price;
	public CartItems(int menuId,String name, int quantity, float price) {
		super();
		this.menuId=menuId;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	
	public String getName()
	{
			return name;
	}
	public void setMenuId(int menuid)
	{
		this.menuId=menuid;
	}
	
	
	public int getMenuId()
	{
		return menuId;
	}
	public void setQuantity(int quantity)
	{
		this.quantity=quantity;
	}
	
	
	public int getQuantity()
	{
		return quantity;
	}
	public void setPrice(float price)
	{
		this.price=price;
	}
	
	
	public float getPrice()
	{
		return price;
	}
	
	
	
	
}
