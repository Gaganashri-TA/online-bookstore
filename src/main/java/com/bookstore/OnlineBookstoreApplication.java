package com.bookstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OnlineBookstoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(OnlineBookstoreApplication.class, args);
        System.out.println("📚 Online Bookstore running at http://localhost:8080");
    }
}