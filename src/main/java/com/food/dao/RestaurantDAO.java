package com.food.dao;

import java.util.List;

import com.food.model.Restaurant;

public interface RestaurantDAO {

    List<Restaurant> getAllRestaurants();

    Restaurant getRestaurantById(int restaurantId);
    
    List<Restaurant> searchRestaurants(String keyword);
    
    int getRestaurantCount();
    
    boolean addRestaurant(Restaurant restaurant);
    
    boolean updateRestaurant(Restaurant restaurant);

    boolean deleteRestaurant(int restaurantId);
}