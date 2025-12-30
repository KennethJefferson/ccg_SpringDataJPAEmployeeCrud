package com.example.springdatajpa.repository;

import com.example.springdatajpa.model.Employee;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Employee Repository Interface.
 *
 * This interface extends CrudRepository to provide automatic CRUD operations
 * for the Employee entity WITHOUT writing any SQL queries.
 *
 * Spring Data JPA Repository Hierarchy:
 * - Repository (marker interface - parent of all)
 * - CrudRepository (provides save, findAll, findById, delete, etc.)
 * - PagingAndSortingRepository (adds pagination and sorting)
 * - JpaRepository (JPA-specific methods, batch operations)
 *
 * CrudRepository<Employee, Integer> means:
 * - Employee: The entity type this repository manages
 * - Integer: The type of the entity's primary key (employeeId)
 *
 * Methods automatically available from CrudRepository:
 * - save(S entity): Saves an entity (create or update)
 * - saveAll(Iterable<S> entities): Saves multiple entities
 * - findById(ID id): Finds entity by primary key
 * - existsById(ID id): Checks if entity exists
 * - findAll(): Returns all entities
 * - findAllById(Iterable<ID> ids): Finds entities by multiple IDs
 * - count(): Returns total count of entities
 * - deleteById(ID id): Deletes entity by ID
 * - delete(T entity): Deletes an entity
 * - deleteAll(): Deletes all entities
 */
@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

    /**
     * Custom query method - finds employees by name.
     * Spring Data JPA automatically generates the query based on method name.
     *
     * @param employeeName The name to search for
     * @return List of employees with matching name
     */
    List<Employee> findByEmployeeName(String employeeName);

    /**
     * Custom query method - finds employees by email.
     *
     * @param employeeEmail The email to search for
     * @return List of employees with matching email
     */
    List<Employee> findByEmployeeEmail(String employeeEmail);

    /**
     * Custom query method - finds employees containing name substring.
     *
     * @param name The name substring to search for
     * @return List of employees whose name contains the substring
     */
    List<Employee> findByEmployeeNameContaining(String name);

    /**
     * Custom query method - finds employees by address.
     *
     * @param address The address to search for
     * @return List of employees with matching address
     */
    List<Employee> findByAddress(String address);
}
