package com.food.controller;

import java.io.IOException;

import com.food.model.User;
import com.fooddelivery.daoimpl.UserDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {


private static final long serialVersionUID = 1L;

@Override
protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    String email = request.getParameter("email");
    String password = request.getParameter("password");

    System.out.println("Entered Email : " + email);
    System.out.println("Entered Password : " + password);

    UserDAOImpl dao = new UserDAOImpl();

    User user = dao.login(email, password);

    System.out.println("User Object : " + user);

    if(user != null) {

        HttpSession session = request.getSession();

        session.setAttribute("loggedUser", user);
        session.setAttribute("userId", user.getUserId());
        response.sendRedirect("restaurants");

    } else {

        response.getWriter().println("Invalid Email or Password");
    }
}

}
