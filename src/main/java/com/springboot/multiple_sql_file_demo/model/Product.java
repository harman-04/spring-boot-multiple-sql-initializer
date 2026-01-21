// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.springboot.multiple_sql_file_demo.model".
package com.springboot.multiple_sql_file_demo.model;

import jakarta.persistence.*;        // JPA annotations for ORM (Object Relational Mapping).
import lombok.AllArgsConstructor;   // Lombok annotation → generates constructor with all fields.
import lombok.Data;                 // Lombok annotation → generates getters, setters, toString, equals, hashCode.
import lombok.NoArgsConstructor;    // Lombok annotation → generates default no-args constructor.

// @Entity → Marks this class as a JPA entity.
// It tells Hibernate: "This class should be mapped to a database table."
@Entity

// @Table(name = "products") → Maps this entity to the "products" table in the database.
// If not specified, Hibernate would default to table name "product".
@Table(name = "products")

// @NoArgsConstructor → Generates a default constructor (required by JPA/Hibernate).
@NoArgsConstructor

// @AllArgsConstructor → Generates a constructor with all fields as parameters.
@AllArgsConstructor

// @Data → Lombok annotation that automatically generates:
// - Getters and setters for all fields
// - toString(), equals(), and hashCode() methods
// This saves boilerplate code.
@Data
public class Product {

    // ================================
    // Field 1: id (Primary Key)
    // ================================
    // @Id → Marks this field as the primary key.
    // @GeneratedValue(strategy = GenerationType.IDENTITY) →
    // Auto-generates the ID using the database's identity column (e.g., AUTO_INCREMENT in MySQL).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ================================
    // Field 2: name
    // ================================
    // Represents the product name.
    // Example: "Laptop", "Mobile Phone".
    private String name;

    // ================================
    // Field 3: price
    // ================================
    // Represents the product price.
    // Stored as a Double (decimal number).
    // Example: 49999.99
    private Double price;

    // ================================
    // Field 4: description
    // ================================
    // Represents a short description of the product.
    // Example: "High-performance gaming laptop".
    private String description;
}