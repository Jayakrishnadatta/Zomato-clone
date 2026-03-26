package com.zomato.server;

import java.io.IOException;

import com.zomato.model.Cart;
import com.zomato.model.CartItems;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Cart cart = (Cart) session.getAttribute("cart");
		if (cart == null) {
			cart = new Cart();
			session.setAttribute("cart", cart);
		}

		String action = request.getParameter("action");
		if (action != null) {
			int menuId = Integer.parseInt(request.getParameter("menuId"));
			if (action.equals("add")) {
				String name = request.getParameter("name");
				float price = Float.parseFloat(request.getParameter("price"));
				int quantity = Integer.parseInt(request.getParameter("quantity"));
				CartItems item = new CartItems(menuId, name, quantity, price);
				cart.addCartItems(item);
			} else if (action.equals("update")) {
				int quantity = Integer.parseInt(request.getParameter("quantity"));
				cart.updateCartItems(menuId, quantity);
			} else if (action.equals("remove")) {
				cart.deleteCartItems(menuId);
			}
		}

		session.setAttribute("cart", cart);
		if ("add".equals(action)) {
			response.sendRedirect("menu?restaurantId=" + request.getParameter("restaurantId") + "&msg=success");
		} else {
			request.getRequestDispatcher("cart.jsp").forward(request, response);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
