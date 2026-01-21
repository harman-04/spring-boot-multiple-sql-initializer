// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.springboot.multiple_sql_file_demo.repository".
package com.springboot.multiple_sql_file_demo.repository;

import com.springboot.multiple_sql_file_demo.model.User; // Importing the User entity.
import org.springframework.data.jpa.repository.JpaRepository; // Provides CRUD operations and query methods.
import org.springframework.stereotype.Repository; // Marks this interface as a Spring-managed repository bean.

// @Repository → Marks this interface as a Spring Data repository.
// It tells Spring Boot: "This is a DAO (Data Access Object) for User entity."
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Extending JpaRepository<User, Long> gives us:
    // - CRUD methods (save, findById, findAll, deleteById, etc.)
    // - Pagination and sorting support
    // - Ability to define custom query methods (e.g., findByEmail, findByUsername)

    // Example usage:
    // userRepository.findAll(); → Returns all users
    // userRepository.findById(1L); → Returns user with ID = 1
    // userRepository.save(new User(...)); → Inserts/updates a user
}