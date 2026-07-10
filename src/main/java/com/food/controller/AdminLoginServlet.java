package com.food.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("admin".equals(username) &&
            "admin123".equals(password)) {

            HttpSession session = request.getSession();

            session.setAttribute("admin", username);

            response.sendRedirect("adminDashboard");

        } else {

            request.setAttribute("error",
                    "Invalid Username or Password");

            request.getRequestDispatcher("adminLogin.jsp")
                   .forward(request, response);
        }
    }
}