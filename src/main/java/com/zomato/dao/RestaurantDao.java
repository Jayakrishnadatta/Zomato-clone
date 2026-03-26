package com.zomato.dao;


import java.util.List;

import com.zomato.model.Restaurant;

public interface RestaurantDao {
	
	int addRestaurant(Restaurant restaurant,String imagepath);
	int updateRestaurant(Restaurant restaurant);
	Restaurant getRestaurant(int restaurantId);
	int deleterRstaurant(int restaaurantId);
	List<Restaurant> getAllRestaurant();

}
