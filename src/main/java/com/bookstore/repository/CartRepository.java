package com.bookstore.repository;

import com.bookstore.model.CartItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CartRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    private RowMapper<CartItem> rowMapper = (rs, rowNum) -> {
        CartItem item = new CartItem();
        item.setId(rs.getInt("id"));
        item.setUserId(rs.getInt("user_id"));
        item.setBookId(rs.getInt("book_id"));
        item.setBookTitle(rs.getString("book_title"));
        item.setBookPrice(rs.getDouble("book_price"));
        item.setQuantity(rs.getInt("quantity"));
        return item;
    };
    
    public List<CartItem> findByUserId(int userId) {
        String sql = "SELECT * FROM cart WHERE user_id = ?";
        return jdbcTemplate.query(sql, rowMapper, userId);
    }
    
    public void save(CartItem item) {
        String sql = "INSERT INTO cart (user_id, book_id, book_title, book_price, quantity) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, item.getUserId(), item.getBookId(), item.getBookTitle(), item.getBookPrice(), item.getQuantity());
    }
    
    public void deleteById(int id) {
        String sql = "DELETE FROM cart WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
    
    public void clearCart(int userId) {
        String sql = "DELETE FROM cart WHERE user_id = ?";
        jdbcTemplate.update(sql, userId);
    }
}