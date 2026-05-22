package com.bookstore.controller;

import com.bookstore.model.Book;
import com.bookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class BookController {
    
    @Autowired
    private BookService bookService;
    
    @GetMapping("/")
    public String home(@RequestParam(required = false) String search, Model model) {
        List<Book> books;
        if (search != null && !search.isEmpty()) {
            books = bookService.searchBooks(search);
            model.addAttribute("search", search);
        } else {
            books = bookService.getAllBooks();
        }
        model.addAttribute("books", books);
        return "index";
    }
    
    @GetMapping("/book/{id}")
    public String bookDetail(@PathVariable int id, Model model, HttpSession session) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        Integer userId = (Integer) session.getAttribute("userId");
        model.addAttribute("loggedIn", userId != null);
        return "book-detail";
    }
}