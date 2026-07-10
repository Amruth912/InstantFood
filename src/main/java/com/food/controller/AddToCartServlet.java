package com.food.controller;

import java.io.IOException;

import com.food.dao.CartDAO;
import com.fooddelivery.daoimpl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {



    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
    	 System.out.println("========== AddToCartServlet Called ==========");
        HttpSession session = request.getSession();

        Integer userId = (Integer) session.getAttribute("userId");
        System.out.println("User Id : " + userId);
        if (userId == null) {
            response.sendRedirect("cart.jsp");
            return;
        }

        int menuId = Integer.parseInt(request.getParameter("menuId"));
        System.out.println("Menu Id : " + menuId);
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        CartDAO cartDAO = new CartDAOImpl();

        cartDAO.addToCart(userId, menuId, quantity);
        System.out.println("Cart Insert Completed");
        response.sendRedirect("cart");
    }
}