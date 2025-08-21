package com.app.controller;

import com.app.dao.ISellerDAO;
import com.app.dao.SellerDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private ISellerDAO sellerDAO = new SellerDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username").trim();
        String password = request.getParameter("password").trim();

        boolean isValidUser = sellerDAO.validateUser(username, password);

        if (isValidUser) {
            HttpSession session = request.getSession(true);
            session.setAttribute("username", username);  // ✅ Store user in session
            response.sendRedirect("check"); // Forward to ProductAvailabilityServlet
        } else {
            response.sendRedirect("error.jsp");
        }
    }
}


