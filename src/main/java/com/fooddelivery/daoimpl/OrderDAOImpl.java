package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.OrderDAO;
import com.food.model.Order;
import com.food.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public int placeOrder(Order order) {

        int orderId = 0;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "INSERT INTO orders(user_id,total_amount,order_status,payment_method,delivery_address) VALUES(?,?,?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, order.getUserId());
            ps.setDouble(2, order.getTotalAmount());
            ps.setString(3, order.getOrderStatus());
            ps.setString(4, order.getPaymentMethod());
            ps.setString(5, order.getDeliveryAddress());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if(rs.next()) {

                orderId = rs.getInt(1);

            }

        }
        catch(Exception e) {

            e.printStackTrace();

        }

        return orderId;
    }

    
    @Override
    public Order getOrderById(int orderId) {

        Order order = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "SELECT * FROM orders WHERE order_id=?";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setPaymentMethod(rs.getString("payment_method"));
                order.setDeliveryAddress(rs.getString("delivery_address"));
                order.setOrderDate(rs.getTimestamp("order_date"));

            }

        }
        catch(Exception e) {

            e.printStackTrace();

        }

        return order;
    }

    @Override
    public boolean updateOrderStatus(int orderId, String status) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "UPDATE orders SET order_status=? WHERE order_id=?";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    @Override
    public List<Order> getOrdersByUser(int userId) {

        List<Order> orderList = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setPaymentMethod(rs.getString("payment_method"));
                order.setDeliveryAddress(rs.getString("delivery_address"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                orderList.add(order);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return orderList;
    }
    @Override
    public boolean clearOrderHistory(int userId) {

        try {

            Connection con = DBConnection.getConnection();

            // Delete order items first
            String sql1 =
            "DELETE oi FROM order_items oi " +
            "JOIN orders o ON oi.order_id = o.order_id " +
            "WHERE o.user_id=?";

            PreparedStatement ps1 =
            con.prepareStatement(sql1);

            ps1.setInt(1, userId);

            ps1.executeUpdate();

            // Delete orders
            String sql2 =
            "DELETE FROM orders WHERE user_id=?";

            PreparedStatement ps2 =
            con.prepareStatement(sql2);

            ps2.setInt(1, userId);

            int rows = ps2.executeUpdate();

            ps1.close();
            ps2.close();
            con.close();

            return rows >= 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    @Override
    public int getOrderCount() {

        int count = 0;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM restaurants";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                count = rs.getInt(1);
            }

            rs.close();
            ps.close();
            con.close();

        } catch(Exception e){

            e.printStackTrace();
        }

        return count;
    }
    
    @Override
    public List<Order> getAllOrders() {

        List<Order> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM orders ORDER BY order_id DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setPaymentMethod(rs.getString("payment_method"));
                order.setDeliveryAddress(rs.getString("delivery_address"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                list.add(order);
            }

        }
        catch(Exception e){

            e.printStackTrace();
        }

        return list;
    }
}