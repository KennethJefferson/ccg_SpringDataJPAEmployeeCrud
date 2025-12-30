# Spring Data JPA Employee CRUD

A Spring Boot application demonstrating Spring Data JPA with CrudRepository for employee entity management. This project shows how to perform CRUD operations without writing any SQL queries.

## Overview

This project demonstrates the power of Spring Data JPA by:
- Creating database tables automatically from Java entity classes
- Performing CRUD operations using CrudRepository interface
- Eliminating boilerplate code for data access layer
- Integrating Hibernate ORM with MySQL/H2 databases

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Hibernate ORM**
- **MySQL 8 / H2 Database**
- **Maven**

## Project Structure

```
Project_SpringDataJPAEmployeeCrud/
├── pom.xml
├── README.md
├── USAGE.md
├── CHANGELOG.md
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/springdatajpa/
│       │       ├── SpringDataJpaApplication.java
│       │       ├── model/
│       │       │   └── Employee.java
│       │       ├── repository/
│       │       │   └── EmployeeRepository.java
│       │       └── controller/
│       │           └── EmployeeController.java
│       └── resources/
│           ├── application.properties
│           └── application-mysql.properties
```

## Key Concepts from Course

### Spring Data JPA

Spring Data JPA simplifies data access by:
- Providing pre-implemented repository interfaces
- Auto-generating queries from method names
- Eliminating manual SQL writing for basic operations

### Repository Hierarchy

```
Repository (marker interface)
    └── CrudRepository (CRUD operations)
        └── PagingAndSortingRepository (pagination, sorting)
            └── JpaRepository (JPA-specific methods)
```

### Entity Annotations

| Annotation | Purpose |
|------------|---------|
| `@Entity` | Marks class as JPA entity |
| `@Table` | Specifies table name |
| `@Id` | Marks primary key field |
| `@GeneratedValue` | Configures ID auto-generation |
| `@Column` | Maps field to column |

## Quick Start

### Option 1: H2 Database (Default - No Setup Required)

```bash
# Clone and navigate to project
cd Project_SpringDataJPAEmployeeCrud

# Run with Maven
mvn spring-boot:run

# Application starts at http://localhost:8080
# H2 Console at http://localhost:8080/h2-console
```

### Option 2: MySQL Database

1. **Create MySQL Database:**
```sql
CREATE DATABASE employee_db;
```

2. **Update Connection Details:**
Edit `application-mysql.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. **Run with MySQL Profile:**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/fetchAll` | Get all employees |
| GET | `/fetch/{id}` | Get employee by ID |
| GET | `/create?employeeName=X&employeeEmail=Y&address=Z` | Create employee |
| POST | `/create` | Create employee (JSON body) |
| GET | `/update?employeeId=X&employeeName=Y` | Update employee name |
| PUT | `/update` | Update employee (JSON body) |
| GET | `/delete?employeeId=X` | Delete employee |
| DELETE | `/delete/{id}` | Delete employee by ID |
| GET | `/count` | Get employee count |
| GET | `/exists/{id}` | Check if employee exists |

## Example Usage

### Create Employee
```bash
# Using query parameters
curl "http://localhost:8080/create?employeeName=Sam&employeeEmail=sam@gmail.com&address=NYC"

# Using JSON
curl -X POST http://localhost:8080/create \
  -H "Content-Type: application/json" \
  -d '{"employeeName":"John","employeeEmail":"john@example.com","address":"Boston"}'
```

### Fetch Employees
```bash
# Get all employees
curl http://localhost:8080/fetchAll

# Get specific employee
curl http://localhost:8080/fetch/1
```

### Update Employee
```bash
# Update name
curl "http://localhost:8080/update?employeeId=1&employeeName=Ronaldo"
```

### Delete Employee
```bash
curl "http://localhost:8080/delete?employeeId=1"
```

## DDL Auto Options

Configure in `application.properties`:

| Value | Behavior |
|-------|----------|
| `create` | Drop and recreate tables on startup |
| `create-drop` | Create on startup, drop on shutdown |
| `update` | Update schema, preserve data |
| `validate` | Validate schema only |
| `none` | No automatic schema management |

## CrudRepository Methods

Methods automatically available:

| Method | Description |
|--------|-------------|
| `save(entity)` | Save or update entity |
| `saveAll(entities)` | Save multiple entities |
| `findById(id)` | Find by primary key |
| `existsById(id)` | Check existence |
| `findAll()` | Get all entities |
| `count()` | Count entities |
| `deleteById(id)` | Delete by ID |
| `delete(entity)` | Delete entity |
| `deleteAll()` | Delete all entities |

## Learning Outcomes

After studying this project, you will understand:

1. **Entity Mapping** - How Java classes map to database tables
2. **Repository Pattern** - How Spring Data repositories work
3. **Auto-Configuration** - How Spring Boot configures JPA/Hibernate
4. **CRUD Operations** - How to perform database operations without SQL
5. **Application Properties** - How to configure database connections

## Troubleshooting

### Common Issues

1. **MySQL Connection Failed**
   - Ensure MySQL is running
   - Check username/password in properties
   - Verify database exists

2. **Table Not Created**
   - Check `spring.jpa.hibernate.ddl-auto=update`
   - Ensure entity has `@Entity` annotation

3. **ID Not Generating**
   - Verify `@GeneratedValue(strategy = GenerationType.AUTO)`
   - Check MySQL auto_increment settings

## References

- [Spring Data JPA Documentation](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Hibernate ORM Guide](https://hibernate.org/orm/documentation/)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)
