package com.food.controller;

import java.io.IOException;

import com.food.dao.RestaurantDAO;
import com.food.model.Restaurant;
import com.fooddelivery.daoimpl.RestaurantDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addRestaurant")
public class AddRestaurantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Restaurant restaurant = new Restaurant();

        restaurant.setRestaurantName(
                request.getParameter("name"));

        restaurant.setCuisineType(
                request.getParameter("cuisine"));

        restaurant.setAddress(
                request.getParameter("address"));

        restaurant.setRating(
                Double.parseDouble(request.getParameter("rating")));

        restaurant.setImagePath(
                request.getParameter("image"));

        RestaurantDAO dao = new RestaurantDAOImpl();

        dao.addRestaurant(restaurant);

        response.sendRedirect("manageRestaurant");
    }
}