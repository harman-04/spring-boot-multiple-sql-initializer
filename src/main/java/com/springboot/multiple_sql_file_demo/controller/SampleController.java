// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.springboot.multiple_sql_file_demo.controller".
package com.springboot.multiple_sql_file_demo.controller;

import com.springboot.multiple_sql_file_demo.model.Product;          // Importing Product entity.
import com.springboot.multiple_sql_file_demo.model.User;             // Importing User entity.
import com.springboot.multiple_sql_file_demo.repository.ProductRepository; // Importing Product repository.
import com.springboot.multiple_sql_file_demo.repository.UserRepository;    // Importing User repository.
import org.springframework.web.bind.annotation.GetMapping;          // Annotation for mapping GET requests.
import org.springframework.web.bind.annotation.RequestMapping;      // Annotation for base URL mapping.
import org.springframework.web.bind.annotation.RestController;      // Marks this class as a REST controller.

import java.util.List; // Used to return lists of entities.

// @RestController → Marks this class as a REST controller.
// It tells Spring Boot: "This class will handle HTTP requests and return JSON responses."
@RestController

// @RequestMapping("/api") → Base URL for all endpoints in this controller.
// Example: http://localhost:8080/api
@RequestMapping("/api")
public class SampleController {

    // ================================
    // Dependencies (Repositories)
    // ================================
    // UserRepository → Provides CRUD operations for User entity.
    private final UserRepository userRepository;

    // ProductRepository → Provides CRUD operations for Product entity.
    private final ProductRepository productRepository;

    // Constructor injection → Spring automatically provides the repositories here.
    public SampleController(UserRepository userRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    // ================================
    // Endpoint 1: GET /api/users
    // ================================
    // Returns all users from the "users" table.
    // Example: GET http://localhost:8080/api/users
    //
    // userRepository.findAll() → Fetches all records from the users table.
    // Spring Data JPA automatically converts the result into JSON.
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ================================
    // Endpoint 2: GET /api/products
    // ================================
    // Returns all products from the "products" table.
    // Example: GET http://localhost:8080/api/products
    //
    // productRepository.findAll() → Fetches all records from the products table.
    // Spring Data JPA automatically converts the result into JSON.
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}