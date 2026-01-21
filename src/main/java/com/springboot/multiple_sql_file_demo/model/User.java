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

// @Data → Lombok annotation that automatically generates:
// - Getters and setters for all fields
// - toString(), equals(), and hashCode() methods
// This saves boilerplate code.
@Data

// @NoArgsConstructor → Generates a default constructor (required by JPA/Hibernate).
@NoArgsConstructor

// @AllArgsConstructor → Generates a constructor with all fields as parameters.
@AllArgsConstructor

// @Table(name="users") → Maps this entity to the "users" table in the database.
// If not specified, Hibernate would default to table name "user".
@Table(name="users")
public class User {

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
    // Field 2: username
    // ================================
    // @Column(nullable = false, length = 50) →
    // - nullable = false → This column cannot be NULL.
    // - length = 50 → Maximum length of the username is 50 characters.
    @Column(nullable = false, length = 50)
    private String username;

    // ================================
    // Field 3: email
    // ================================
    // @Column(nullable = false, unique = true, length = 100) →
    // - nullable = false → Email cannot be NULL.
    // - unique = true → Ensures no two users can have the same email.
    // - length = 100 → Maximum length of the email is 100 characters.
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // ================================
    // Field 4: password
    // ================================
    // @Column(nullable = false, length = 100) →
    // - nullable = false → Password cannot be NULL.
    // - length = 100 → Maximum length of the password is 100 characters.
    @Column(nullable = false, length = 100)
    private String password;
}