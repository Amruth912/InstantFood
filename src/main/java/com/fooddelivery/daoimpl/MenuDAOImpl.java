package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.MenuDAO;
import com.food.model.Menu;
import com.food.util.DBConnection;

public class MenuDAOImpl implements MenuDAO {

    @Override
    public List<Menu> getMenuByRestaurant(int restaurantId) {

        List<Menu> menuList = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM menu WHERE restaurant_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setCategory(rs.getString("category"));
                menu.setImagePath(rs.getString("image_path"));
                menu.setAvailable(rs.getBoolean("is_available"));

                menuList.add(menu);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return menuList;
    }

    @Override
    public Menu getMenuById(int menuId) {

        Menu menu = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM menu WHERE menu_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, menuId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                menu = new Menu();

                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setCategory(rs.getString("category"));
                menu.setImagePath(rs.getString("image_path"));
                menu.setAvailable(rs.getBoolean("is_available"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return menu;
    }
    
    @Override
    public int getMenuCount() {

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

}