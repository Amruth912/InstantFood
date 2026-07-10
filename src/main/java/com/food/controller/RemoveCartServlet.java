package com.food.controller;
import jakarta.servlet.http.HttpSession;
import com.fooddelivery.daoimpl.CartDAOImpl;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RemoveCartServlet
 */
@WebServlet("/removeCart")
public class RemoveCartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public RemoveCartServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doPost(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession();

	    Integer userId = (Integer) session.getAttribute("userId");

	    if(userId == null){
	        response.sendRedirect("login.jsp");
	        return;
	    }

	    int menuId = Integer.parseInt(request.getParameter("menuId"));

	    CartDAOImpl dao = new CartDAOImpl();

	    dao.removeItem(userId, menuId);

	    response.sendRedirect("cart");
	}

}
