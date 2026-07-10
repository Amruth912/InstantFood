package com.food.dao;

import java.util.List;
import com.food.model.CartItem;

public interface CartDAO {

    boolean addToCart(int userId, int menuId, int quantity);

    List<CartItem> getCartItems(int userId);

    boolean updateQuantity(int userId, int menuId, int quantity);

    boolean removeItem(int userId, int menuId);

}