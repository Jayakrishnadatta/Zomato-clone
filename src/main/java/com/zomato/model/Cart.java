package com.zomato.model;

import java.util.Map;
import java.util.HashMap;

public class Cart {

	private Map<Integer,CartItems> carts;
	public Cart() {
		this.carts = new HashMap<>();
	}

	public void addCartItems(CartItems cartItems)
	{
		int id = cartItems.getMenuId();
		if(carts.containsKey(id)){
			CartItems existing = carts.get(id);
			existing.setQuantity(existing.getQuantity() + cartItems.getQuantity());
		} else {
			carts.put(id, cartItems);
		}
	}
	
	
	public void updateCartItems(int menuId, int quantity)
	{
		if(carts.containsKey(menuId)){
			CartItems item = carts.get(menuId);
			item.setQuantity(quantity);
		}
	}
	
	
	public void deleteCartItems(int menuId)
	{
		carts.remove(menuId);
	}

	public Map<Integer, CartItems> getCarts()
	{
		return carts;
	}
	
	
	
	
	
	
	
	
}
