package com.food.controller;

import java.io.IOException;

import com.food.dao.UserDAO;
import com.food.model.User;
import com.fooddelivery.daoimpl.UserDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer userId = (Integer) session.getAttribute("userId");

        if(userId == null){
            response.sendRedirect("login.jsp");
            return;
        }

        UserDAO dao = new UserDAOImpl();

        User user = dao.getUserById(userId);

        request.setAttribute("user", user);

        request.getRequestDispatcher("profile.jsp")
               .forward(request, response);
    }
}