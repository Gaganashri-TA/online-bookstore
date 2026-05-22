package com.bookstore.controller;

import com.bookstore.model.Book;
import com.bookstore.model.CartItem;
import com.bookstore.service.BookService;
import com.bookstore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @Autowired
    private BookService bookService;
    
    @GetMapping("/cart")
    public String viewCart(Model model, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        
        List<CartItem> cartItems = cartService.getUserCart(userId);
        double total = cartService.calculateTotal(cartItems);
        
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        return "cart";
    }
    
    @PostMapping("/cart/add")
    public String addToCart(@RequestParam int bookId, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        
        Book book = bookService.getBookById(bookId);
        cartService.addToCart(userId, book);
        return "redirect:/cart";
    }
    
    @GetMapping("/cart/remove/{id}")
    public String removeFromCart(@PathVariable int id) {
        cartService.removeFromCart(id);
        return "redirect:/cart";
    }
    
    @GetMapping("/checkout")
    public String checkoutPage(Model model, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        
        List<CartItem> cartItems = cartService.getUserCart(userId);
        double total = cartService.calculateTotal(cartItems);
        
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        return "checkout";
    }
    
    @PostMapping("/checkout/confirm")
    public String confirmCheckout(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        
        cartService.checkout(userId);
        return "redirect:/checkout/success";
    }
    
    @GetMapping("/checkout/success")
    public String checkoutSuccess() {
        return "checkout-success";
    }
}