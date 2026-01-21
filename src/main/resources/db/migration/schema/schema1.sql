-- db/migration/schema/schema1.sql
-- schema1.sql → Defines the "users" table

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,   -- Primary key column
                                         -- INT → integer type
                                         -- AUTO_INCREMENT → automatically generates unique IDs
                                         -- PRIMARY KEY → ensures each user has a unique identifier

    username VARCHAR(50) NOT NULL,       -- Stores the username
                                         -- VARCHAR(50) → up to 50 characters
                                         -- NOT NULL → cannot be empty

    email VARCHAR(100) NOT NULL,         -- Stores the email address
                                         -- VARCHAR(100) → up to 100 characters
                                         -- NOT NULL → cannot be empty
                                         -- (In JPA entity, we also marked this as UNIQUE)

    password VARCHAR(100) NOT NULL       -- Stores the password
                                         -- VARCHAR(100) → up to 100 characters
                                         -- NOT NULL → cannot be empty
);