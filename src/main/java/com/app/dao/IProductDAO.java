package com.app.dao;

import com.app.model.Product;
import java.util.List;

public interface IProductDAO {
    Product getProductById(String id);
    boolean addProduct(Product p);
    boolean updateProduct(Product p);
    boolean deleteProduct(String id);
    List<Product> getAllProducts();
}