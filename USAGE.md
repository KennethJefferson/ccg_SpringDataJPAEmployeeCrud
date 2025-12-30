# Usage Guide - Spring Data JPA Employee CRUD

This document provides detailed usage instructions and examples for the Spring Data JPA Employee CRUD application.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.x (optional - H2 is default)
- IDE (IntelliJ IDEA, Eclipse/STS, VS Code)

## Running the Application

### Method 1: Using Maven (Recommended)

```bash
# Navigate to project directory
cd Project_SpringDataJPAEmployeeCrud

# Run with default H2 database
mvn spring-boot:run

# Run with MySQL database
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

### Method 2: Using JAR

```bash
# Build the JAR
mvn clean package

# Run the JAR
java -jar target/spring-data-jpa-employee-crud-1.0.0.jar

# Run with MySQL profile
java -jar target/spring-data-jpa-employee-crud-1.0.0.jar --spring.profiles.active=mysql
```

### Method 3: Using IDE

1. Import as Maven project
2. Run `SpringDataJpaApplication.java`
3. Application starts at `http://localhost:8080`

## Database Setup

### H2 Database (Default)

No setup required! H2 runs in-memory automatically.

Access H2 Console:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:employeedb`
- Username: `sa`
- Password: (leave blank)

### MySQL Database

1. **Install MySQL** and start the service

2. **Create Database:**
```sql
CREATE DATABASE employee_db;
USE employee_db;
```

3. **Configure Connection:**
Edit `src/main/resources/application-mysql.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

4. **Run with MySQL Profile:**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## API Reference

### Base URL
```
http://localhost:8080
```

---

### CREATE Operations

#### Create Employee (Query Parameters)

**Request:**
```bash
GET /create?employeeName=Sam&employeeEmail=sam@gmail.com&address=New York
```

**Response:**
```json
{
    "employeeId": 1,
    "employeeName": "Sam",
    "employeeEmail": "sam@gmail.com",
    "address": "New York"
}
```

**cURL Example:**
```bash
curl "http://localhost:8080/create?employeeName=Sam&employeeEmail=sam@gmail.com&address=New%20York"
```

#### Create Employee (JSON Body)

**Request:**
```bash
POST /create
Content-Type: application/json

{
    "employeeName": "John",
    "employeeEmail": "john@example.com",
    "address": "Boston"
}
```

**Response:**
```json
{
    "employeeId": 2,
    "employeeName": "John",
    "employeeEmail": "john@example.com",
    "address": "Boston"
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8080/create \
  -H "Content-Type: application/json" \
  -d '{"employeeName":"John","employeeEmail":"john@example.com","address":"Boston"}'
```

---

### READ Operations

#### Fetch All Employees

**Request:**
```bash
GET /fetchAll
```

**Response:**
```json
[
    {
        "employeeId": 1,
        "employeeName": "Sam",
        "employeeEmail": "sam@gmail.com",
        "address": "New York"
    },
    {
        "employeeId": 2,
        "employeeName": "John",
        "employeeEmail": "john@example.com",
        "address": "Boston"
    }
]
```

**cURL Example:**
```bash
curl http://localhost:8080/fetchAll
```

#### Fetch Single Employee

**Request:**
```bash
GET /fetch/1
```

**Response:**
```json
{
    "employeeId": 1,
    "employeeName": "Sam",
    "employeeEmail": "sam@gmail.com",
    "address": "New York"
}
```

**cURL Example:**
```bash
curl http://localhost:8080/fetch/1
```

#### Check Employee Exists

**Request:**
```bash
GET /exists/1
```

**Response:**
```
true
```

**cURL Example:**
```bash
curl http://localhost:8080/exists/1
```

#### Get Employee Count

**Request:**
```bash
GET /count
```

**Response:**
```
2
```

**cURL Example:**
```bash
curl http://localhost:8080/count
```

---

### UPDATE Operations

#### Update Employee Name (Query Parameters)

**Request:**
```bash
GET /update?employeeId=1&employeeName=Ronaldo
```

**Response:**
```json
{
    "employeeId": 1,
    "employeeName": "Ronaldo",
    "employeeEmail": "sam@gmail.com",
    "address": "New York"
}
```

**cURL Example:**
```bash
curl "http://localhost:8080/update?employeeId=1&employeeName=Ronaldo"
```

#### Update Employee (JSON Body)

**Request:**
```bash
PUT /update
Content-Type: application/json

{
    "employeeId": 1,
    "employeeName": "Ronaldo Updated",
    "employeeEmail": "ronaldo@example.com",
    "address": "Madrid"
}
```

**Response:**
```json
{
    "employeeId": 1,
    "employeeName": "Ronaldo Updated",
    "employeeEmail": "ronaldo@example.com",
    "address": "Madrid"
}
```

**cURL Example:**
```bash
curl -X PUT http://localhost:8080/update \
  -H "Content-Type: application/json" \
  -d '{"employeeId":1,"employeeName":"Ronaldo Updated","employeeEmail":"ronaldo@example.com","address":"Madrid"}'
```

---

### DELETE Operations

#### Delete Employee (Query Parameter)

**Request:**
```bash
GET /delete?employeeId=1
```

**Response:**
```
Employee with employeeId 1 is deleted
```

**cURL Example:**
```bash
curl "http://localhost:8080/delete?employeeId=1"
```

#### Delete Employee (Path Variable)

**Request:**
```bash
DELETE /delete/2
```

**Response:**
```
Employee with ID 2 deleted successfully
```

**cURL Example:**
```bash
curl -X DELETE http://localhost:8080/delete/2
```

#### Delete All Employees

**Request:**
```bash
DELETE /deleteAll
```

**Response:**
```
Deleted 5 employees
```

**cURL Example:**
```bash
curl -X DELETE http://localhost:8080/deleteAll
```

---

### Custom Query Operations

#### Find by Name

**Request:**
```bash
GET /findByName?name=Sam
```

**cURL Example:**
```bash
curl "http://localhost:8080/findByName?name=Sam"
```

#### Find by Email

**Request:**
```bash
GET /findByEmail?email=sam@gmail.com
```

**cURL Example:**
```bash
curl "http://localhost:8080/findByEmail?email=sam@gmail.com"
```

#### Search by Name (Contains)

**Request:**
```bash
GET /searchByName?name=am
```

**cURL Example:**
```bash
curl "http://localhost:8080/searchByName?name=am"
```

---

## Testing Workflow

### Complete CRUD Test Sequence

```bash
# 1. Create first employee
curl "http://localhost:8080/create?employeeName=Sam&employeeEmail=sam@gmail.com&address=NYC"
# Returns: {"employeeId":1,"employeeName":"Sam","employeeEmail":"sam@gmail.com","address":"NYC"}

# 2. Create second employee
curl "http://localhost:8080/create?employeeName=Adam&employeeEmail=adam@gmail.com&address=LA"
# Returns: {"employeeId":2,"employeeName":"Adam","employeeEmail":"adam@gmail.com","address":"LA"}

# 3. Fetch all employees
curl http://localhost:8080/fetchAll
# Returns: [{"employeeId":1,...},{"employeeId":2,...}]

# 4. Fetch single employee
curl http://localhost:8080/fetch/1
# Returns: {"employeeId":1,"employeeName":"Sam",...}

# 5. Update employee name
curl "http://localhost:8080/update?employeeId=1&employeeName=Ronaldo"
# Returns: {"employeeId":1,"employeeName":"Ronaldo",...}

# 6. Verify update
curl http://localhost:8080/fetchAll
# Returns: [{"employeeId":1,"employeeName":"Ronaldo",...},...]

# 7. Delete employee
curl "http://localhost:8080/delete?employeeId=1"
# Returns: "Employee with employeeId 1 is deleted"

# 8. Verify deletion
curl http://localhost:8080/fetchAll
# Returns: [{"employeeId":2,...}]

# 9. Check count
curl http://localhost:8080/count
# Returns: 1
```

## Viewing SQL Queries

With `spring.jpa.show-sql=true`, you'll see Hibernate queries in console:

```sql
Hibernate: select e1_0.employee_id,e1_0.address,e1_0.employee_email,e1_0.employee_name from employee_details e1_0
Hibernate: insert into employee_details (address,employee_email,employee_name) values (?,?,?)
Hibernate: delete from employee_details where employee_id=?
```

## Troubleshooting

### Issue: "Table not created"
**Solution:** Ensure `spring.jpa.hibernate.ddl-auto=update` or `create` in properties

### Issue: "Connection refused"
**Solution:** Check MySQL is running and credentials are correct

### Issue: "ID not auto-generating"
**Solution:** Verify `@GeneratedValue(strategy = GenerationType.AUTO)` on ID field

### Issue: "Empty response from /fetchAll"
**Solution:** Create employees first - database starts empty

## Best Practices

1. **Use JSON for complex updates** - More flexible than query parameters
2. **Check existence before update/delete** - Avoid errors on missing records
3. **Use H2 for development** - No setup required, fast iteration
4. **Use MySQL for production** - Persistent data, better performance
5. **Enable SQL logging for debugging** - See exactly what Hibernate does
