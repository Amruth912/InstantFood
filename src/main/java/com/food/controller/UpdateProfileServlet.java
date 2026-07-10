package com.food.controller;

import java.io.IOException;

import com.food.dao.UserDAO;
import com.food.model.User;
import com.fooddelivery.daoimpl.UserDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer userId = (Integer)session.getAttribute("userId");

        if(userId==null){

            response.sendRedirect("login.jsp");
            return;
        }

        User user = new User();

        user.setUserId(userId);
        user.setName(request.getParameter("name"));
        user.setEmail(request.getParameter("email"));
        user.setPhone(request.getParameter("phone"));
        user.setAddress(request.getParameter("address"));

        UserDAO dao = new UserDAOImpl();

        dao.updateUser(user);

        response.sendRedirect("profile");
    }
}