package com.zomato.server;

import java.io.IOException;

import com.zomato.dao.UserDao;
import com.zomato.daoimple.UserDaoImple;
import com.zomato.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		UserDao userDao = new UserDaoImple();
		User user = userDao.getUserDao(email);

		if (user != null && user.getPassword().equals(password)) {
			// User exists and password matches
			HttpSession session = request.getSession();
			session.setAttribute("user", user);
			response.sendRedirect(request.getContextPath() + "/restaurant");
		} else {
			// User does not exist or password incorrect
			if (user == null) {
				response.sendRedirect(request.getContextPath() + "/index.html"); // Assuming index.html is the registration/create page
			} else {
				response.sendRedirect(request.getContextPath() + "/login.jsp?error=invalid");
			}
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("login.jsp").forward(request, response);
	}
}
