# Online Shopping Cart Management System — PBL

A modern ecommerce demo built with Java 17, Spring Boot, HTML, CSS and JavaScript.

## Features
- Browse and filter products
- Add products to cart
- Increase/decrease quantities
- Remove cart items
- Calculate subtotal
- Demo checkout (no payment)

## Java Collection Framework
- `ArrayList<Product>` stores the product catalogue.
- `HashMap<Integer, CartItem>` stores cart entries by product ID.

## Run
1. Install JDK 17+ and Maven.
2. Open this project folder in VS Code or IntelliJ.
3. Run `mvn spring-boot:run` in the project terminal.
4. Visit http://localhost:8080

## REST API
- GET `/api/products`
- GET `/api/cart`
- POST `/api/cart` — JSON: `{"productId":101,"quantity":1}`
- PUT `/api/cart/{id}` — JSON: `{"quantity":2}`
- DELETE `/api/cart/{id}`
- POST `/api/checkout`

## Notes
Data is held in memory using Java collections and resets when the server restarts. Product images are loaded from Unsplash and need internet access. Checkout is a demo only; no payment or permanent order storage is included.
