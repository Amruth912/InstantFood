package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.RestaurantDAO;
import com.food.model.Restaurant;
import com.food.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM restaurants";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Restaurant restaurant =
                        new Restaurant();

                restaurant.setRestaurantId(
                        rs.getInt("restaurant_id"));

                restaurant.setRestaurantName(
                        rs.getString("restaurant_name"));

                restaurant.setCuisineType(
                        rs.getString("cuisine_type"));

                restaurant.setAddress(
                        rs.getString("address"));

                restaurant.setPhone(
                        rs.getString("phone"));

                restaurant.setRating(
                        rs.getDouble("rating"));

                list.add(restaurant);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    @Override
    public List<Restaurant> searchRestaurants(String keyword) {

        List<Restaurant> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "SELECT * FROM restaurants WHERE restaurant_name LIKE ? OR cuisine_type LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Restaurant r = new Restaurant();

                r.setRestaurantId(rs.getInt("restaurant_id"));
                r.setRestaurantName(rs.getString("restaurant_name"));
                r.setCuisineType(rs.getString("cuisine_type"));
                r.setAddress(rs.getString("address"));
                r.setRating(rs.getDouble("rating"));

                list.add(r);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }
    
    @Override
    public int getRestaurantCount() {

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
    public boolean addRestaurant(Restaurant restaurant) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "INSERT INTO restaurants(restaurant_name,cuisine_type,address,rating,image_path) VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, restaurant.getRestaurantName());
            ps.setString(2, restaurant.getCuisineType());
            ps.setString(3, restaurant.getAddress());
            ps.setDouble(4, restaurant.getRating());
            ps.setString(5, restaurant.getImagePath());

            return ps.executeUpdate() > 0;

        } catch(Exception e){

            e.printStackTrace();
        }

        return false;
    }
    @Override
    public Restaurant getRestaurantById(int restaurantId) {
        return null;
    }
    
    @Override
    public boolean updateRestaurant(Restaurant restaurant) {
        return false;
    }
    
    @Override
    public boolean deleteRestaurant(int restaurantId) {
        return false;
    }
}