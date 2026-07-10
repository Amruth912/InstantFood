package com.food.dao;

import com.food.model.User;

public interface UserDAO {

    boolean registerUser(User user);

    User login(String email, String password);

    User getUserById(int userId);

    boolean updateUser(User user);
    
    int getUserCount();
}