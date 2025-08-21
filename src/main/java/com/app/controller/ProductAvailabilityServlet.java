package com.app.controller;

import com.app.dao.ProductDAO;
import com.app.model.Product;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ProductAvailabilityServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String productId = request.getParameter("productId");

        ProductDAO productDAO = new ProductDAO();
        List<Product> allProducts = productDAO.getAllProducts();
        request.setAttribute("allProducts", allProducts);

        // Validar ID
        if (productId != null && !productId.trim().isEmpty()) {
            Product product = productDAO.getProductById(productId.trim());

            if (product != null) {
                boolean isAvailable = product.isAvailable();
                request.setAttribute("product", product);
                request.setAttribute("isAvailable", isAvailable);
            } else {
                request.setAttribute("error", "Product ID not found.");
            }
        }

        request.getRequestDispatcher("ProductAvailability.jsp").forward(request, response);
    }
}
