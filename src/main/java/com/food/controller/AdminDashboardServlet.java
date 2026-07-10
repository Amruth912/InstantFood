package com.food.controller;

import java.io.IOException;

import com.food.dao.AdminDAO;
import com.fooddelivery.daoimpl.AdminDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Object admin = session.getAttribute("admin");

        if(admin == null){

            response.sendRedirect("adminLogin.jsp");
            return;
        }

        AdminDAO dao = new AdminDAOImpl();

        request.setAttribute("totalUsers", dao.getTotalUsers());
        request.setAttribute("totalRestaurants", dao.getTotalRestaurants());
        request.setAttribute("totalOrders", dao.getTotalOrders());
        request.setAttribute("totalRevenue", dao.getTotalRevenue());

        request.getRequestDispatcher("adminDashboard.jsp")
               .forward(request, response);
    }
}