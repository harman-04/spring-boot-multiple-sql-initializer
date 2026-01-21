// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.springboot.multiple_sql_file_demo.repository".
package com.springboot.multiple_sql_file_demo.repository;

import com.springboot.multiple_sql_file_demo.model.Product; // Importing the Product entity.
import org.springframework.data.jpa.repository.JpaRepository; // Provides CRUD operations and query methods.
import org.springframework.stereotype.Repository; // Marks this interface as a Spring-managed repository bean.

// @Repository → Marks this interface as a Spring Data repository.
// It tells Spring Boot: "This is a DAO (Data Access Object) for Product entity."
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Extending JpaRepository<Product, Long> gives us:
    // - CRUD methods (save, findById, findAll, deleteById, etc.)
    // - Pagination and sorting support
    // - Ability to define custom query methods (e.g., findByName, findByPriceGreaterThan)

    // Example usage:
    // productRepository.findAll(); → Returns all products
    // productRepository.findById(1L); → Returns product with ID = 1
    // productRepository.save(new Product(...)); → Inserts/updates a product
}