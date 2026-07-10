package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.CartDAO;
import com.food.model.CartItem;
import com.food.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    @Override

    public boolean addToCart(int userId, int menuId, int quantity) {
    	System.out.println("Inside CartDAOImpl");
        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String check =
                    "SELECT quantity FROM cart WHERE user_id=? AND menu_id=?";

            PreparedStatement cps =
                    con.prepareStatement(check);

            cps.setInt(1, userId);
            cps.setInt(2, menuId);

            ResultSet rs = cps.executeQuery();
            System.out.println("Inside addToCart()");
            System.out.println("UserId = " + userId);
            System.out.println("MenuId = " + menuId);

            if(rs.next()) {

                int oldQty = rs.getInt("quantity");

                String update =
                        "UPDATE cart SET quantity=? WHERE user_id=? AND menu_id=?";

                PreparedStatement ups =
                        con.prepareStatement(update);

                ups.setInt(1, oldQty + quantity);
                ups.setInt(2, userId);
                ups.setInt(3, menuId);

                status = ups.executeUpdate() > 0;
                System.out.println("Updating Existing Item");
            } else {

                String insert =
                        "INSERT INTO cart(user_id,menu_id,quantity) VALUES(?,?,?)";

                PreparedStatement ps =
                        con.prepareStatement(insert);

                ps.setInt(1,userId);
                ps.setInt(2,menuId);
                ps.setInt(3,quantity);

                status = ps.executeUpdate() > 0;
                System.out.println("Inserting New Item");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public List<CartItem> getCartItems(int userId) {

        List<CartItem> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "SELECT m.menu_id,m.item_name,m.price,c.quantity,m.image_path " +
            "FROM cart c JOIN menu m " +
            "ON c.menu_id=m.menu_id " +
            "WHERE c.user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,userId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                CartItem item = new CartItem();

                item.setMenuId(rs.getInt("menu_id"));
                item.setItemName(rs.getString("item_name"));
                item.setPrice(rs.getDouble("price"));
                item.setQuantity(rs.getInt("quantity"));
                item.setImagePath(rs.getString("image_path"));

                list.add(item);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean updateQuantity(int userId,
                                  int menuId,
                                  int quantity) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE cart SET quantity=? WHERE user_id=? AND menu_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, quantity);
            ps.setInt(2, userId);
            ps.setInt(3, menuId);

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean removeItem(int userId,
                              int menuId) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "DELETE FROM cart WHERE user_id=? AND menu_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,userId);
            ps.setInt(2,menuId);

            return ps.executeUpdate()>0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}