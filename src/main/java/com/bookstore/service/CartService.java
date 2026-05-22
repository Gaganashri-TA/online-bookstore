package com.bookstore.service;

import com.bookstore.model.Book;
import com.bookstore.model.CartItem;
import com.bookstore.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartService {
    
    @Autowired
    private CartRepository cartRepository;
    
    public List<CartItem> getUserCart(int userId) {
        return cartRepository.findByUserId(userId);
    }
    
    public void addToCart(int userId, Book book) {
        CartItem item = new CartItem();
        item.setUserId(userId);
        item.setBookId(book.getId());
        item.setBookTitle(book.getTitle());
        item.setBookPrice(book.getPrice());
        item.setQuantity(1);
        cartRepository.save(item);
    }
    
    public void removeFromCart(int cartItemId) {
        cartRepository.deleteById(cartItemId);
    }
    
    public void checkout(int userId) {
        cartRepository.clearCart(userId);
    }
    
    public double calculateTotal(List<CartItem> items) {
        return items.stream().mapToDouble(i -> i.getBookPrice() * i.getQuantity()).sum();
    }
}