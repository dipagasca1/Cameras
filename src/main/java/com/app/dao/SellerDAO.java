package com.app.dao;

import com.app.dao.DBConnection;
import com.app.dao.ISellerDAO;
import java.sql.*;

public class SellerDAO implements ISellerDAO {
	@Override
	public boolean validateUser(String username, String password) {
	    String query = "SELECT * FROM users WHERE username = ? AND password = ?";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(query)) {

	        stmt.setString(1, username);
	        stmt.setString(2, password);

	        ResultSet rs = stmt.executeQuery();
	        return rs.next();

	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
}

