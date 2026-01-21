-- db/migration/schema/schema2.sql
-- schema2.sql → Defines the "products" table

CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,   -- Primary key column
                                         -- INT → integer type
                                         -- AUTO_INCREMENT → automatically generates unique IDs
                                         -- PRIMARY KEY → ensures each product has a unique identifier

    name VARCHAR(100) NOT NULL,          -- Stores the product name
                                         -- VARCHAR(100) → up to 100 characters
                                         -- NOT NULL → cannot be empty

    price DECIMAL(10,2) NOT NULL,        -- Stores the product price
                                         -- DECIMAL(10,2) → numeric type with 10 digits total, 2 after decimal
                                         -- Example: 49999.99
                                         -- NOT NULL → cannot be empty

    description VARCHAR(255)             -- Stores product description
                                         -- VARCHAR(255) → up to 255 characters
                                         -- Can be NULL (optional field)
);