package com.food.controller;

import java.io.IOException;

import com.food.dao.OrderDAO;
import com.fooddelivery.daoimpl.OrderDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/clearHistory")
public class ClearHistoryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer userId =
                (Integer) session.getAttribute("userId");

        if(userId == null){

            response.sendRedirect("login.jsp");
            return;
        }

        OrderDAO dao = new OrderDAOImpl();

        dao.clearOrderHistory(userId);

        response.sendRedirect("orders");
    }
}