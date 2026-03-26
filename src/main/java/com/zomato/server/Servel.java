package com.zomato.server;

import java.io.IOException;
import java.io.PrintWriter;

import com.zomato.daoimple.UserDaoImple;
import com.zomato.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Servel extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	
	String name=req.getParameter("name");
	String email=req.getParameter("email");
	String password=req.getParameter("password");
	String phoneNumber=req.getParameter("phoneNumber");
	String role=req.getParameter("role");
	
	
	PrintWriter out = resp.getWriter();
		
	User user = new User (name, email, password, phoneNumber, role);
	
	UserDaoImple userDaoImple = new UserDaoImple();
	int userDao = userDaoImple.addUserDao(user);
	
		if(userDao >=1)
		{

			out.println("<h2>Hi " + name + ", your account was successfully created!</h2>");
		}else {
			out.println("<h2>hi "+name +"your account is not created</h2>");
		}
	
	
	
	
	
	
	
	}

}
