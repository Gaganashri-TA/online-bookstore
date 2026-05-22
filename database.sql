CREATE DATABASE IF NOT EXISTS bookstore_db;
USE bookstore_db;

CREATE TABLE books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    author VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    description TEXT,
    image_url VARCHAR(500)
);

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE cart (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    book_id INT NOT NULL,
    book_title VARCHAR(200) NOT NULL,
    book_price DECIMAL(10,2) NOT NULL,
    quantity INT DEFAULT 1,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (book_id) REFERENCES books(id)
);

INSERT INTO books (title, author, price, description) VALUES
('The Great Gatsby', 'F. Scott Fitzgerald', 12.99, 'A story of decadence and excess.'),
('To Kill a Mockingbird', 'Harper Lee', 14.99, 'The unforgettable novel of a childhood in a sleepy Southern town.'),
('1984', 'George Orwell', 11.99, 'A dystopian social science fiction novel.'),
('Pride and Prejudice', 'Jane Austen', 9.99, 'A romantic novel of manners.');