package com.food.util;

import com.food.model.User;
import com.fooddelivery.daoimpl.UserDAOImpl;

public class UserDAOTest {

    public static void main(String[] args) {

        User user = new User();

        user.setName("Amruth");
        user.setEmail("amruth@gmail.com");
        user.setPassword("12345");
        user.setPhone("9876543210");
        user.setAddress("Bangalore");

        UserDAOImpl dao = new UserDAOImpl();

        boolean result = dao.registerUser(user);

        if(result) {
            System.out.println("User Registered Successfully");
        } else {
            System.out.println("Registration Failed");
        }
    }
}