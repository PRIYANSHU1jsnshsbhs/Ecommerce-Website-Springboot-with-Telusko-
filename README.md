# E-Commerce Application

A full-stack e-commerce application built with Spring Boot (backend) and React (frontend) featuring product management, shopping cart, and order processing capabilities.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Database Configuration](#database-configuration)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Frontend Routes](#frontend-routes)
- [Key Functionalities](#key-functionalities)
- [Troubleshooting](#troubleshooting)
- [Contributing](#contributing)

## 🎯 Overview

This is a modern e-commerce platform that allows users to browse products, add them to cart, and place orders. The application features a RESTful API backend built with Spring Boot and two React frontend implementations (ecom-frontend-5 and t-ecom) showcasing different UI approaches.

## ✨ Features

### Product Management
- ✅ Add new products with images
- ✅ Update existing products (with or without changing images)
- ✅ Delete products
- ✅ View product details
- ✅ Search products by keyword
- ✅ Filter products by category
- ✅ Product image storage in database

### Shopping Cart
- ✅ Add products to cart
- ✅ Update product quantities
- ✅ Remove products from cart
- ✅ Persistent cart using localStorage
- ✅ Real-time stock validation
- ✅ Calculate total price

### Order Processing
- ✅ Place orders with customer information
- ✅ Automatic stock deduction
- ✅ Order history viewing
- ✅ Order tracking with unique order IDs

## 🛠 Technology Stack

### Backend
- **Framework**: Spring Boot 3.5.7
- **Language**: Java 23
- **Database**: PostgreSQL 18.0
- **ORM**: Hibernate/JPA
- **Build Tool**: Maven
- **Libraries**:
  - Spring Data JPA
  - Spring Web
  - Lombok
  - PostgreSQL JDBC Driver
  - HikariCP (Connection Pooling)

### Frontend
- **Framework**: React 18
- **Build Tool**: Vite
- **HTTP Client**: Axios
- **Routing**: React Router DOM
- **UI Components**: React Bootstrap
- **Notifications**: React Toastify
- **Internationalization**: i18next

## 📁 Project Structure

```
ecommerce/
├── SpringEcom/SpringEcom/          # Backend application
│   ├── src/main/java/com/telusko/SpringEcom/
│   │   ├── controller/             # REST controllers
│   │   │   ├── HelloController.java
│   │   │   ├── OrderController.java
│   │   │   └── ProductController.java
│   │   ├── model/                  # Entity classes
│   │   │   ├── Order.java
│   │   │   ├── OrderItem.java
│   │   │   └── Product.java
│   │   │   └── dto/                # Data Transfer Objects
│   │   │       ├── OrderRequest.java
│   │   │       ├── OrderResponse.java
│   │   │       ├── OrderItemRequest.java
│   │   │       └── OrderItemResponse.java
│   │   ├── repository/             # JPA repositories
│   │   │   ├── OrderRepo.java
│   │   │   └── ProductRepository.java
│   │   ├── service/                # Business logic
│   │   │   ├── OrderService.java
│   │   │   └── ProductService.java
│   │   └── SpringEcomApplication.java
│   ├── src/main/resources/
│   │   └── application.properties  # Configuration
│   └── pom.xml                     # Maven dependencies
│
├── ecom-frontend-5/                # Frontend (Version 1)
│   ├── src/
│   │   ├── components/
│   │   │   ├── Home.jsx
│   │   │   ├── Navbar.jsx
│   │   │   ├── Product.jsx
│   │   │   ├── Cart.jsx
│   │   │   ├── AddProduct.jsx
│   │   │   ├── UpdateProduct.jsx
│   │   │   └── CheckoutPopup.jsx
│   │   ├── Context/
│   │   │   └── Context.jsx        # Global state management
│   │   ├── App.jsx
│   │   └── main.jsx
│   └── package.json
│
└── t-ecom/                         # Frontend (Version 2 - Enhanced)
    ├── src/
    │   ├── components/
    │   │   ├── Home.jsx
    │   │   ├── Navbar.jsx
    │   │   ├── Product.jsx
    │   │   ├── Cart.jsx
    │   │   ├── Order.jsx
    │   │   ├── SearchResults.jsx
    │   │   ├── AddProduct.jsx
    │   │   ├── UpdateProduct.jsx
    │   │   └── CheckoutPopup.jsx
    │   ├── App.jsx
    │   └── main.jsx
    └── package.json
```

## 📦 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK)** 17 or higher
- **Maven** 3.6 or higher
- **PostgreSQL** 18.0 or higher
- **Node.js** 18 or higher
- **npm** or **yarn** package manager
- **Git** (for version control)

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd ecommerce
```

### 2. Database Setup

#### Create PostgreSQL Database

```sql
-- Connect to PostgreSQL (default port: 5432, or 5433 if configured)
psql -U postgres -p 5433

-- Create database
CREATE DATABASE ecomdb;

-- Connect to the database
\c ecomdb

-- Tables will be auto-created by Hibernate on first run
```

#### Configure Database Connection

Edit `SpringEcom/SpringEcom/src/main/resources/application.properties`:

```properties
spring.application.name=SpringEcom
 
spring.datasource.url=jdbc:postgresql://localhost:5433/ecomdb
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.datasource.hikari.auto-commit=false
```

### 3. Backend Setup

```bash
cd SpringEcom/SpringEcom

# Clean and install dependencies
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 4. Frontend Setup

#### Option 1: ecom-frontend-5 (Standard UI)

```bash
cd ecom-frontend-5

# Install dependencies
npm install

# Run development server
npm run dev
```

Frontend will run on `http://localhost:5173`

#### Option 2: t-ecom (Enhanced UI with Search)

```bash
cd t-ecom

# Install dependencies
npm install

# Create .env file
echo "VITE_BASE_URL=http://localhost:8080" > .env

# Run development server
npm run dev
```

Frontend will run on `http://localhost:5173`

## 🗄 Database Configuration

### Entity Relationships

```
Product (1) ←──→ (Many) OrderItem (Many) ←──→ (1) Order
```

### Key Tables

#### products
- `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- `name` (VARCHAR)
- `description` (TEXT)
- `brand` (VARCHAR)
- `price` (DECIMAL)
- `category` (VARCHAR)
- `release_date` (DATE)
- `product_available` (BOOLEAN)
- `stock_quantity` (INTEGER)
- `image_name` (VARCHAR)
- `image_type` (VARCHAR)
- `image_data` (BYTEA)

#### orders
- `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- `order_id` (VARCHAR, UNIQUE)
- `customer_name` (VARCHAR)
- `email` (VARCHAR)
- `status` (VARCHAR)
- `order_date` (DATE)

#### order_item
- `id` (INTEGER, PRIMARY KEY, AUTO_INCREMENT)
- `product_id` (BIGINT, FOREIGN KEY → products)
- `order_id` (BIGINT, FOREIGN KEY → orders)
- `quantity` (INTEGER)
- `total_price` (DECIMAL)

## 🔌 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Product Endpoints

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/products` | Get all products | - |
| GET | `/product/{id}` | Get product by ID | - |
| GET | `/product/{id}/image` | Get product image | - |
| GET | `/products/search?keyword={keyword}` | Search products | - |
| POST | `/product` | Create new product | MultipartFile + Product JSON |
| PUT | `/product/{id}` | Update product | MultipartFile + Product JSON |
| DELETE | `/product/{id}` | Delete product | - |

### Order Endpoints

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/orders` | Get all orders | - |
| POST | `/orders/place` | Place new order | OrderRequest JSON |

### Sample Request Bodies

#### Create/Update Product
```json
{
  "name": "Levis Jeans",
  "description": "Premium denim jeans",
  "brand": "Levis",
  "price": 89.99,
  "category": "fashion",
  "releaseDate": "2024-01-15",
  "productAvailable": true,
  "stockQuantity": 50
}
```
*Note: Send as multipart/form-data with imageFile*

#### Place Order
```json
{
  "customerName": "John Doe",
  "email": "john@example.com",
  "items": [
    {
      "productId": 1,
      "quantity": 2
    },
    {
      "productId": 3,
      "quantity": 1
    }
  ]
}
```

## 🌐 Frontend Routes

### ecom-frontend-5 Routes

| Route | Component | Description |
|-------|-----------|-------------|
| `/` | Home | Product listing with category filter |
| `/add_product` | AddProduct | Add new product form |
| `/cart` | Cart | Shopping cart view |
| `/product/:id` | Product | Product details page |
| `/product/update/:id` | UpdateProduct | Edit product form |

### t-ecom Routes

| Route | Component | Description |
|-------|-----------|-------------|
| `/` | Home | Enhanced product listing |
| `/search-results` | SearchResults | Search results page |
| `/add-product` | AddProduct | Add new product form |
| `/cart` | Cart | Shopping cart view |
| `/orders` | Order | Order history |
| `/product/:id` | Product | Product details page |
| `/product/update/:id` | UpdateProduct | Edit product form |

## 🔑 Key Functionalities

### Product Image Handling

The application stores product images directly in the PostgreSQL database as BYTEA (binary data):

1. **Upload**: Images are sent as `MultipartFile` and stored with metadata (name, type, data)
2. **Retrieve**: Images are served with proper `Content-Type` headers
3. **Update**: Optional - can update product without changing image

### Stock Management

- Stock quantity is automatically decremented when orders are placed
- Cart validates available stock before allowing quantity increases
- Negative stock is prevented through validation

### Order Processing Flow

1. User adds products to cart (stored in localStorage)
2. User proceeds to checkout and enters customer details
3. Backend validates product availability and stock
4. Order is created with unique order ID (format: `ORD{UUID}`)
5. Stock is decremented for all ordered items
6. Order items are saved with product references
7. Order response is returned with order details

### State Management

- **Global Context**: Product data, cart, error states (ecom-frontend-5)
- **Local Storage**: Cart persistence across sessions
- **React State**: Component-level state management

## 🐛 Troubleshooting

### Common Issues

#### Backend won't start
```bash
# Check if port 8080 is already in use
netstat -ano | findstr :8080

# Kill process if needed
taskkill /PID <process_id> /F

# Check PostgreSQL connection
psql -U postgres -p 5433 -d ecomdb
```

#### Database connection failed
- Verify PostgreSQL is running
- Check credentials in `application.properties`
- Ensure database `ecomdb` exists
- Verify port number (5432 or 5433)

#### Frontend CORS errors
- Ensure `@CrossOrigin` is present in controllers
- Check that backend is running on port 8080
- Verify API base URL in frontend configuration

#### Images not displaying
- Check `Content-Type` header is set correctly
- Verify image data is stored in database
- Ensure blob response type is used in frontend

#### Orders fail with null ID error
- This was fixed by changing `ddl-auto` to `create` once
- Ensure Order.id has `@GeneratedValue` annotation
- Verify OrderRepo uses `JpaRepository<Order, Long>`

#### Product update fails with 400 error
- Ensure `imageFile` is marked as `required = false` in controller
- Check that service preserves existing image when not provided
- Don't send null for imageFile - omit it from FormData

## 📝 Best Practices Implemented

1. **DTO Pattern**: Separate request/response objects from entities
2. **Repository Pattern**: Data access abstraction with JPA
3. **Service Layer**: Business logic separation from controllers
4. **Error Handling**: Try-catch blocks with meaningful error messages
5. **Validation**: Stock validation, null checks, constraint validation
6. **Logging**: Console logging for debugging order placement
7. **Lazy Loading**: OrderItem relationships use `LAZY` fetch
8. **Transaction Management**: Proper cascading for order-item relationships

## 🔐 Security Considerations

**Note**: This is a development/learning project. For production, implement:

- Authentication & Authorization (JWT/OAuth2)
- Input validation and sanitization
- SQL injection prevention (already using JPA)
- XSS protection
- HTTPS/TLS encryption
- Rate limiting
- File upload size limits and type validation
- Password encryption
- CSRF protection

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is created for educational purposes.

## 👥 Authors

- **Navin Reddy** - [navinreddy20](https://github.com/navinreddy20)

## 🙏 Acknowledgments

- Spring Boot Documentation
- React Documentation
- PostgreSQL Documentation
- Bootstrap Documentation
- Udemy Course Materials

---

**Happy Coding! 🚀**

For issues or questions, please open an issue in the repository.
