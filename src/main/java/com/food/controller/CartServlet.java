package com.food.controller;

import java.io.IOException;
import java.util.List;

import com.food.dao.CartDAO;
import com.food.model.CartItem;
import com.fooddelivery.daoimpl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer userId =
                (Integer)session.getAttribute("userId");

        if(userId==null){

            response.sendRedirect("login.jsp");
            return;
        }

        CartDAO dao = new CartDAOImpl();

        List<CartItem> cartList =
                dao.getCartItems(userId);

        request.setAttribute("cartList", cartList);
        session.setAttribute("cartList", cartList);

        request.getRequestDispatcher("cart.jsp")
               .forward(request,response);
    }
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);

    }
}