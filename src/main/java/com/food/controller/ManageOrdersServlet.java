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

@WebServlet("/manageOrders")
public class ManageOrdersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        OrderDAO dao = new OrderDAOImpl();

        List<Order> orderList = dao.getAllOrders();

        request.setAttribute("orderList", orderList);

        request.getRequestDispatcher("manageOrders.jsp")
               .forward(request, response);
    }
}