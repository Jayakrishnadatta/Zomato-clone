package com.zomato.server;

import java.io.IOException;
import com.zomato.daoimple.UserDaoImple;
import com.zomato.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Retrieve form data from register.jsp
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phoneNum = request.getParameter("phoneNum");
        String address = request.getParameter("address");
        String role = request.getParameter("role");

        // Create a new User object
        // Using constructor: User(String name, String email, String password, String phoneNum, String address, String role)
        User user = new User(name, email, password, phoneNum, address, role);

        // Call DAO to save user
        UserDaoImple userDao = new UserDaoImple();
        int result = userDao.addUserDao(user);

        // Handle the result
        if (result > 0) {
            // Registration successful - redirect to login
            response.sendRedirect("login.jsp?status=registered");
        } else {
            // Registration failed - redirect back with error
            response.sendRedirect("register.jsp?error=failed");
        }
    }
}
