-- db/migration/data/data1.sql
-- This SQL script inserts multiple rows into the "users" table.
-- It is typically placed in db/migration/data/ (for Flyway or manual initialization).

INSERT INTO users(username, email, password) VALUES
    -- Row 1: User with username "user1"
    ('user1', 'mahesh@example.com', 'Mahesh@123'),

    -- Row 2: User with username "user2"
    ('user2', 'eswar@example.com', 'Eswar@123'),

    -- Row 3: User with username "user3"
    ('user3', 'raju@example.com', 'Raju@123'),

    -- Row 4: User with username "user4"
    ('user4', 'jagan@example.com', 'Jagan@123');