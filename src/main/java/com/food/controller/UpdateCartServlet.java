package com.food.controller;
import jakarta.servlet.http.HttpSession;
import com.fooddelivery.daoimpl.CartDAOImpl;
import java.io.IOException;

import com.food.dao.CartDAO;
import com.fooddelivery.daoimpl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateCart")
public class UpdateCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer userId =
                (Integer) session.getAttribute("userId");

        if(userId==null){
            response.sendRedirect("login.jsp");
            return;
        }

        int menuId =
                Integer.parseInt(request.getParameter("menuId"));

        int quantity =
                Integer.parseInt(request.getParameter("quantity"));

        CartDAO dao = new CartDAOImpl();

        if(quantity<=0){
            dao.removeItem(userId, menuId);
        }
        else{
            dao.updateQuantity(userId, menuId, quantity);
        }

        response.sendRedirect("cart");
    }
}