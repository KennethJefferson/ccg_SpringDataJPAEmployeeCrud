# Spring Data JPA Employee CRUD - AI Assistant Guide

## Project Context

This is a Spring Boot application demonstrating Spring Data JPA with CrudRepository for employee entity management. The project was generated from course transcripts (Lectures 38-41) from the Java Spring Boot course.

## Key Files

| File | Purpose |
|------|---------|
| `pom.xml` | Maven dependencies (Spring Boot, JPA, MySQL, H2) |
| `SpringDataJpaApplication.java` | Main application entry point |
| `model/Employee.java` | JPA entity mapped to `employee_details` table |
| `repository/EmployeeRepository.java` | CrudRepository interface |
| `controller/EmployeeController.java` | REST endpoints for CRUD |
| `application.properties` | H2 database config (default) |
| `application-mysql.properties` | MySQL database config |

## Architecture

```
Controller → Repository (CrudRepository) → JPA/Hibernate → Database
```

No service layer - controller directly uses repository (as taught in course).

## Important Patterns

### Entity Mapping
```java
@Entity
@Table(name = "employee_details")
public class Employee implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer employeeId;

    @Column(name = "employee_name")
    private String employeeName;
}
```

### Repository Pattern
```java
public interface EmployeeRepository extends CrudRepository<Employee, Integer> {
    // Automatic CRUD methods provided
    // Custom queries by method naming convention
    List<Employee> findByEmployeeName(String name);
}
```

## Common Tasks

### Adding New Fields
1. Add field to `Employee.java` with `@Column`
2. Add getter/setter
3. Update constructors
4. Restart application (ddl-auto=update handles schema)

### Adding Custom Queries
Add method to `EmployeeRepository.java`:
```java
// Spring Data JPA generates query from method name
List<Employee> findByAddressContaining(String address);
```

### Switching to MySQL
1. Create database: `CREATE DATABASE employee_db;`
2. Update credentials in `application-mysql.properties`
3. Run: `mvn spring-boot:run -Dspring-boot.run.profiles=mysql`

## Testing Endpoints

```bash
# Create
curl "http://localhost:8080/create?employeeName=Test&employeeEmail=test@test.com&address=NYC"

# Read
curl http://localhost:8080/fetchAll
curl http://localhost:8080/fetch/1

# Update
curl "http://localhost:8080/update?employeeId=1&employeeName=Updated"

# Delete
curl "http://localhost:8080/delete?employeeId=1"
```

## Potential Improvements

1. **Add Service Layer** - Separate business logic from controller
2. **Add Validation** - Use `@Valid` and validation annotations
3. **Add Exception Handling** - Global exception handler with `@ControllerAdvice`
4. **Use JpaRepository** - More features than CrudRepository
5. **Add Pagination** - Use `PagingAndSortingRepository`
6. **Add DTOs** - Separate API models from entities
7. **Add Tests** - Unit and integration tests

## Course Learning Points

From the transcripts, key concepts covered:
1. Spring Data JPA eliminates manual SQL writing
2. CrudRepository provides pre-built CRUD methods
3. Entity annotations map Java to database tables
4. DDL-auto manages schema (create, update, validate)
5. Hibernate handles ORM under the hood

## Dependencies

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
</dependency>
```

The `spring-boot-starter-data-jpa` includes:
- Hibernate
- Spring Data JPA
- Spring ORM
