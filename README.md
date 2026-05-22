# Online Bookstore - Full Stack Java Project

## Overview
A complete online bookstore web application built with Spring MVC, JDBC, and MySQL.

## Features Implemented
- ✅ Homepage displaying list of books
- ✅ Search bar to find books by name
- ✅ Book details page with description and price
- ✅ Add to Cart functionality
- ✅ Cart page with remove option and total price
- ✅ Checkout page with order confirmation
- ✅ User authentication (Login/Register)

## API Endpoints
| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/` | Homepage with all books |
| GET | `/books` | Fetch all books |
| GET | `/books/:id` | Fetch book details |
| POST | `/cart/add` | Add book to cart |
| GET | `/cart` | Get user's cart |
| GET | `/cart/remove/:id` | Remove book from cart |
| GET | `/checkout` | Checkout page |
| POST | `/checkout/confirm` | Place order |

## Tech Stack
- **Backend:** Java, Spring Boot, Spring MVC
- **Database:** JDBC with MySQL
- **Frontend:** Thymeleaf, HTML, CSS
- **Build Tool:** Maven

## How to Run

### Prerequisites
- Java 11 or higher
- MySQL Server
- Maven

### Step 1: Setup Database
```bash
mysql -u root -p < database.sql
```

### Step 2: Update Database Credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.password=your_mysql_password
```

### Step 3: Run the Application
```bash
mvn spring-boot:run
```

### Step 4: Access the Application
Open browser and go to: `http://localhost:8080`

### Demo Login
- Username: `demo`
- Password: `demo123`

## Project Structure
```
online-bookstore/
├── demo/
│   └── index.html          # Standalone demo (works in any browser)
├── src/main/java/com/bookstore/
│   ├── controller/         # REST controllers
│   ├── model/              # Entity classes
│   ├── repository/         # JDBC data access
│   └── service/            # Business logic
├── src/main/resources/
│   ├── static/             # CSS/JS files
│   └── templates/          # Thymeleaf HTML files
├── pom.xml                 # Maven dependencies
└── database.sql            # Database schema
```

## Demo Version
Open `demo/index.html` in any browser to see a working demo without setting up the backend.

## License
MIT
