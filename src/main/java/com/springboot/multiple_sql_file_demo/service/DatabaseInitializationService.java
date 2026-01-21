// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.springboot.multiple_sql_file_demo.service".
package com.springboot.multiple_sql_file_demo.service;

import jakarta.annotation.PostConstruct;                 // @PostConstruct → Runs a method after bean initialization.
import org.springframework.beans.factory.annotation.Value; // @Value → Injects values from application properties or resources.
import org.springframework.core.io.Resource;              // Represents a resource (like a file in classpath).
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator; // Executes SQL scripts on a DataSource.
import org.springframework.stereotype.Service;            // Marks this class as a Spring service bean.

import javax.sql.DataSource;                              // Represents the database connection pool.
import java.util.Arrays;                                  // Utility for working with arrays.

// @Service → Marks this class as a Spring-managed service bean.
// It will be automatically detected and instantiated by Spring Boot.
@Service
public class DatabaseInitializationService {

    // DataSource → Represents the database connection.
    // Spring Boot auto-configures this based on application.properties (e.g., JDBC URL, username, password).
    private final DataSource dataSource;

     @Value("classpath:db/migration/schema/*.sql")
    // Loads all SQL files from the "db/migration/schema" folder in the classpath.
    // These files typically contain CREATE TABLE statements.
    private Resource[] schemaScripts;

     @Value("classpath:db/migration/data/*.sql")
    // Loads all SQL files from the "db/migration/data" folder in the classpath.
    // These files typically contain INSERT statements (sample data).
    private Resource[] dataScripts;

    // Constructor injection → Spring automatically provides the DataSource bean here.
    public DatabaseInitializationService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // @PostConstruct → Runs this method automatically after the bean is created.
    // This ensures the database is initialized before the application starts serving requests.
    @PostConstruct
    public void initializeDatabase() {
        // Execute schema scripts (create tables).
        executeScripts(schemaScripts);

        // Execute data scripts (insert sample data).
        executeScripts(dataScripts);
    }

    // Helper method to execute an array of SQL scripts.
    private void executeScripts(Resource[] scripts) {
        Arrays.stream(scripts).forEach(script -> {
            // ResourceDatabasePopulator → Executes SQL from a resource file.
            ResourceDatabasePopulator populator = new ResourceDatabasePopulator(script);

            // Execute the SQL script against the provided DataSource.
            populator.execute(dataSource);
        });
    }
}