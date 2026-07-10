package com.food.controller;

import java.io.IOException;
import java.util.List;

import com.food.dao.RestaurantDAO;
import com.food.model.Restaurant;
import com.fooddelivery.daoimpl.RestaurantDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/manageRestaurant")
public class ManageRestaurantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if(session.getAttribute("admin")==null){

            response.sendRedirect("adminLogin.jsp");
            return;
        }

        RestaurantDAO dao = new RestaurantDAOImpl();

        List<Restaurant> restaurants =
                dao.getAllRestaurants();

        request.setAttribute("restaurants", restaurants);

        request.getRequestDispatcher("manageRestaurant.jsp")
               .forward(request,response);
    }
}