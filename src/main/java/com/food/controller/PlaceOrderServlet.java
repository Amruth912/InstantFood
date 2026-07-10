package com.food.controller;

import java.io.IOException;
import java.util.List;

import com.food.dao.CartDAO;
import com.food.dao.OrderDAO;
import com.food.dao.OrderItemDAO;
import com.food.model.CartItem;
import com.food.model.Order;
import com.food.model.OrderItem;
import com.fooddelivery.daoimpl.CartDAOImpl;
import com.fooddelivery.daoimpl.OrderDAOImpl;
import com.fooddelivery.daoimpl.OrderItemDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String address = request.getParameter("address");
        String payment = request.getParameter("payment");

        CartDAO cartDAO = new CartDAOImpl();

        List<CartItem> cartList = cartDAO.getCartItems(userId);

        if (cartList == null || cartList.isEmpty()) {

            response.sendRedirect("cart");

            return;
        }

        double total = 0;

        for (CartItem item : cartList) {

            total += item.getTotalPrice();
        }

        Order order = new Order();

        order.setUserId(userId);
        order.setTotalAmount(total);
        order.setOrderStatus("Placed");
        order.setPaymentMethod(payment);
        order.setDeliveryAddress(address);

        OrderDAO orderDAO = new OrderDAOImpl();

        int orderId = orderDAO.placeOrder(order);

        OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

        for (CartItem item : cartList) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(orderId);
            orderItem.setMenuId(item.getMenuId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getPrice());

            orderItemDAO.addOrderItem(orderItem);
        }

        // Remove all items from cart
        for (CartItem item : cartList) {

            cartDAO.removeItem(userId, item.getMenuId());
        }

        session.removeAttribute("cartList");

        response.sendRedirect("orderSuccess.jsp");
    }
}