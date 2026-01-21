# ️ Spring Boot: Multiple SQL File Initialization

## Project Overview
In many enterprise applications, you cannot rely on Hibernate to automatically manage your database schema (`ddl-auto`). This project demonstrates a custom **Database Initialization Service** that scans specific folders for SQL scripts and executes them in a controlled order (Schema first, then Data) using the `ResourceDatabasePopulator`.



---

##  Technical Concepts

### 1. Programmatic Initialization
Instead of using the default `schema.sql` and `data.sql` (which are limited to one file each), this project uses a custom `@Service` to handle **multiple** files.
* **`ResourceDatabasePopulator`**: A Spring utility that can take any SQL resource and execute it against a `DataSource`.
* **`@PostConstruct`**: Ensures that the scripts are run exactly once, immediately after the service is initialized but before the application starts accepting requests.

### 2. Wildcard Resource Loading
Using Spring's `@Value` with wildcards allows the application to be flexible:
`@Value("classpath:db/migration/schema/*.sql")`
This automatically detects and loads every `.sql` file in the directory, allowing you to split your schema into manageable pieces (e.g., `users.sql`, `products.sql`).

### 3. Turning off Hibernate DDL
To avoid conflicts, we set `spring.jpa.hibernate.ddl-auto=none`.
- **Why?**: We want our manual SQL scripts to have "full authority" over the database structure. This prevents Hibernate from trying to change what we have manually defined.

---

##  Component Reference

### `DatabaseInitializationService.java`
The core logic of the project. It handles:
1. **Injection**: Receives the `DataSource`.
2. **Discovery**: Finds all SQL files in the `db/migration` path.
3. **Execution**: Loops through schema scripts first, then data scripts to maintain referential integrity.

### `resources/db/migration/`
The project structure is organized for clarity:
- `/schema/`: Contains `CREATE TABLE` statements (e.g., `schema1.sql`, `schema2.sql`).
- `/data/`: Contains `INSERT` statements for seeding (e.g., `data1.sql`, `data2.sql`).



---

##  Execution Flow

1. **Spring Context Starts**: The `DataSource` bean is created using the Aiven MySQL credentials.
2. **Service Init**: `DatabaseInitializationService` is instantiated.
3. **PostConstruct**:
    - `schema1.sql` and `schema2.sql` are executed (Tables created).
    - `data1.sql` and `data2.sql` are executed (Users and Products inserted).
4. **API Ready**: The `SampleController` can now fetch the data that was just seeded.

---

##  How to Test

1. **Database Configuration**:
    - Update `application.properties` with your MySQL host, username, and password.
    - Note: The current config is set for a secure Aiven MySQL instance.
2. **Run Application**: Execute `MultipleSqlFileDemoApplication.java`.
3. **Verify via API**:
    - **Users**: `GET http://localhost:8080/api/users`
    - **Products**: `GET http://localhost:8080/api/products`
4. **Verify via Console**: Check your MySQL terminal. You will see the `users` and `products` tables populated with the data from the `.sql` files.