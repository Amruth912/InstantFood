package com.food.controller;

import java.io.IOException;
import java.util.List;

import com.food.dao.OrderDAO;
import com.food.model.Order;
import com.fooddelivery.daoimpl.OrderDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/orders")
public class OrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        OrderDAO orderDAO = new OrderDAOImpl();

        List<Order> orderList = orderDAO.getOrdersByUser(userId);

        request.setAttribute("orderList", orderList);

        request.getRequestDispatcher("orderHistory.jsp")
               .forward(request, response);
    }
}