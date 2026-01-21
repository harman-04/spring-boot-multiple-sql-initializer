-- data2.sql → Inserts sample product records into the "products" table.
-- This file is typically placed in db/migration/data/ and executed at startup
-- by DatabaseInitializationService (or Flyway/Liquibase) to pre-populate data.

INSERT INTO products(name, price, description) VALUES
    -- Row 1: Product with name "Product 1"
    -- Price: 19.99 → stored as DECIMAL(10,2)
    -- Description: "Description for product 1"
    ('Product 1', 19.99, 'Description for product 1'),

    -- Row 2: Product with name "Product 2"
    -- Price: 49.99
    -- Description: "Description for product 2"
    ('Product 2', 49.99, 'Description for product 2'),

    -- Row 3: Product with name "Product 3"
    -- Price: 59.99
    -- Description: "Description for product 3"
    ('Product 3', 59.99, 'Description for product 3'),

    -- Row 4: Product with name "Product 4"
    -- Price: 29.99
    -- Description: "Description for product 4"
    ('Product 4', 29.99, 'Description for product 4');