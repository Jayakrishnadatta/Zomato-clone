package com.zomato.server;

import java.io.IOException;
import java.util.List;

import com.zomato.daoimple.MenuDaoImple;
import com.zomato.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class MenuServlet extends HttpServlet {
	


	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String restaurantIdStr = req.getParameter("restaurantId");
		int Id = 0;
		if (restaurantIdStr != null) {
			Id = Integer.parseInt(restaurantIdStr.trim());
		}
		req.getSession().setAttribute("lastRestaurantId", Id);
		MenuDaoImple menuDaoImple = new MenuDaoImple();
		     List<Menu> menuByRestaurant = menuDaoImple.getMenuByRestaurant(Id);
		     for (Menu menu : menuByRestaurant) {
				System.out.println(menu);
			}
		     req.setAttribute("menuByRestaurant", menuByRestaurant);
		     RequestDispatcher rd= req.getRequestDispatcher("/menu.jsp");
		     rd.forward(req, resp);
	}

}
