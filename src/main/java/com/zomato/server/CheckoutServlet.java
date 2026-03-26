package com.zomato.server;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Map;

import com.zomato.daoimple.OrdersDaoImple;
import com.zomato.model.Cart;
import com.zomato.model.CartItems;
import com.zomato.model.Orders;
import com.zomato.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CheckoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String status = request.getParameter("status");
		if ("success".equals(status)) {
			request.getRequestDispatcher("checkout.jsp").forward(request, response);
			return;
		}

		HttpSession session = request.getSession();
		Cart cart = (Cart) session.getAttribute("cart");
		User user = (User) session.getAttribute("user");

		if (user == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}

		if (cart == null || cart.getCarts().isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/cart");
		} else {
			request.getRequestDispatcher("checkout.jsp").forward(request, response);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Cart cart = (Cart) session.getAttribute("cart");
		User user = (User) session.getAttribute("user");
		
		if (user != null && cart != null && !cart.getCarts().isEmpty()) {
			String paymentMethod = request.getParameter("payment");
			float totalAmount = 0;
			
			for (Map.Entry<Integer, CartItems> entry : cart.getCarts().entrySet()) {
				totalAmount += entry.getValue().getPrice() * entry.getValue().getQuantity();
			}
            
            Integer lastRestaurantId = (Integer) session.getAttribute("lastRestaurantId");
            int restaurantId = (lastRestaurantId != null) ? lastRestaurantId : 1; 

			String orderStatus = "Placed";
			Orders order = new Orders(user.getUserId(), restaurantId, totalAmount, orderStatus, new Timestamp(System.currentTimeMillis()), paymentMethod);
			
			OrdersDaoImple ordersDao = new OrdersDaoImple();
			int orderId = ordersDao.addOrders(order);

			if (orderId > 0) {
				// Save items to orderItems table
				com.zomato.daoimple.OrderItemDaoImple orderItemDao = new com.zomato.daoimple.OrderItemDaoImple();
				for (Map.Entry<Integer, CartItems> entry : cart.getCarts().entrySet()) {
					CartItems cartItem = entry.getValue();
					double subTotal = (double) cartItem.getPrice() * cartItem.getQuantity();
					
					// Assuming orderItemId=0 for auto-increment
					com.zomato.model.OrderItems orderItem = new com.zomato.model.OrderItems(
						0, 
						orderId, 
						cartItem.getMenuId(), 
						cartItem.getQuantity(), 
						(double) cartItem.getPrice(), 
						subTotal
					);
					orderItemDao.addOrderItem(orderItem);
				}
				
				session.removeAttribute("cart");
				response.sendRedirect(request.getContextPath() + "/checkout?status=success");
			} else {
				response.sendRedirect(request.getContextPath() + "/checkout?status=error");
			}
		} else {
			response.sendRedirect(request.getContextPath() + "/cart");
		}
	}
}
