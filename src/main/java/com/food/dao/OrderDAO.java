package com.food.dao;

import java.util.List;
import com.food.model.Order;

public interface OrderDAO {

    // Place a new order
    int placeOrder(Order order);

    // View all orders of a user
    List<Order> getOrdersByUser(int userId);

    // Get a particular order
    Order getOrderById(int orderId);

    // Update order status
    List<Order> getAllOrders();
    boolean updateOrderStatus(int orderId, String status);
    
    boolean clearOrderHistory(int userId);
    
    int getOrderCount();

}

