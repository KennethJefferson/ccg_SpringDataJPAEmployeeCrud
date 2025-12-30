# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2024-01-15

### Added

#### Core Features
- **Employee Entity** - JPA entity with auto-generated ID
  - Annotations: `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column`
  - Implements `Serializable` for object state persistence
  - Table name: `employee_details`

- **Employee Repository** - CrudRepository interface
  - Extends `CrudRepository<Employee, Integer>`
  - Automatic CRUD methods: save, findAll, findById, delete, etc.
  - Custom query methods: findByEmployeeName, findByEmployeeEmail

- **Employee Controller** - REST endpoints for CRUD operations
  - CREATE: `/create` (GET with params, POST with JSON)
  - READ: `/fetchAll`, `/fetch/{id}`, `/exists/{id}`, `/count`
  - UPDATE: `/update` (GET with params, PUT with JSON)
  - DELETE: `/delete`, `/delete/{id}`, `/deleteAll`

#### Database Support
- **H2 Database** - Default in-memory database
  - H2 Console enabled at `/h2-console`
  - Zero configuration required

- **MySQL Database** - Production-ready configuration
  - Separate profile: `application-mysql.properties`
  - Run with `-Dspring-boot.run.profiles=mysql`

#### Configuration
- `application.properties` - Main configuration
  - JPA/Hibernate settings
  - SQL logging enabled
  - DDL auto-update mode

- `application-mysql.properties` - MySQL profile
  - Connection pooling (HikariCP)
  - MySQL 8 dialect

#### Documentation
- `README.md` - Project overview and quick start
- `USAGE.md` - Detailed API reference with examples
- `CHANGELOG.md` - Version history

### Technical Details

#### Dependencies
- Spring Boot 3.2.0
- Spring Data JPA
- Hibernate ORM 6.x
- MySQL Connector J
- H2 Database

#### JPA Annotations Used
| Annotation | Location | Purpose |
|------------|----------|---------|
| `@Entity` | Class | Marks as JPA entity |
| `@Table(name="employee_details")` | Class | Sets table name |
| `@Id` | Field | Primary key |
| `@GeneratedValue(strategy=AUTO)` | Field | Auto-generate ID |
| `@Column` | Field | Map to column |

#### CrudRepository Methods Available
- `save(S entity)` - Create or update
- `saveAll(Iterable<S> entities)` - Batch save
- `findById(ID id)` - Find by primary key
- `existsById(ID id)` - Check existence
- `findAll()` - Get all entities
- `findAllById(Iterable<ID> ids)` - Find multiple by ID
- `count()` - Count entities
- `deleteById(ID id)` - Delete by ID
- `delete(T entity)` - Delete entity
- `deleteAll()` - Delete all

### Notes

This project is generated from the Java Spring Boot course lectures:
- Lecture 38: Spring Data and JPA Introduction
- Lecture 39: Example of Spring Data
- Lecture 40: Example using Crud Repository
- Lecture 41: Example using Crud Repository Continues

Key learning outcomes:
1. Spring Data JPA eliminates boilerplate SQL code
2. CrudRepository provides automatic CRUD operations
3. Entity annotations map Java objects to database tables
4. Hibernate handles object-relational mapping
5. Application properties configure database behavior
