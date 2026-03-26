package com.zomato.server;

import java.io.IOException;
import java.util.List;

import com.zomato.daoimple.RestaurantDaoImple;
import com.zomato.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RestaurantServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		RestaurantDaoImple restaurantDaoImple = new RestaurantDaoImple();
		List<Restaurant> allRestaurant = restaurantDaoImple.getAllRestaurant();
		
		req.setAttribute("allRestaurant", allRestaurant);
		
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("/restaurant.jsp");
		requestDispatcher.forward(req, resp);
		
	}

}
