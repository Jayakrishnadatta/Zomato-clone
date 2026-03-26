package com.zomato.dao;

import java.util.List;

import com.zomato.model.Menu;

public interface MenuDao {
	
	int addMenu(Menu menu);
	int updateMenu(Menu menu);
	Menu getMenu(int menuId);
	List<Menu> getMenuByRestaurant(int restaurantId);
	int deleteMenu(int menuId);
	List<Menu> getAllMenu();

}
