// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.springboot.multiple_sql_file_demo".
package com.springboot.multiple_sql_file_demo;

import org.springframework.boot.SpringApplication;             // Provides a way to launch the Spring Boot application.
import org.springframework.boot.autoconfigure.SpringBootApplication; // Marks this class as the main Spring Boot app.

// @SpringBootApplication → This is a special annotation that combines three important features:
// 1. @Configuration → Allows defining beans and configuration inside this class.
// 2. @EnableAutoConfiguration → Automatically configures Spring Boot based on dependencies (e.g., Web, JPA, JDBC).
// 3. @ComponentScan → Automatically scans the package and sub-packages for Spring components (@Entity, @Repository, @Service, @Controller).
//
// In short: It tells Spring Boot "This is the main application class, start everything from here."
@SpringBootApplication
public class MultipleSqlFileDemoApplication {

    // main() method → Entry point of the Spring Boot application.
    // When you run this method, Spring Boot starts:
    // - Creates an application context (Spring container).
    // - Configures beans (controllers, services, repositories, etc.).
    // - Starts an embedded server (like Tomcat) if it's a web app.
    // - Executes schema and data SQL files (via DatabaseInitializationService).
    // - Makes REST endpoints (like /api/users and /api/products) available.
    public static void main(String[] args) {
        SpringApplication.run(MultipleSqlFileDemoApplication.class, args);
    }
}