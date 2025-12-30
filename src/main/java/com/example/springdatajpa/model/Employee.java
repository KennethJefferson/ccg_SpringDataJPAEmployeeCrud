package com.example.springdatajpa.model;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 * Employee Entity Class.
 *
 * This class is mapped to the "employee_details" table in the database.
 * Spring Data JPA uses these annotations to:
 * - Create the table automatically (with ddl-auto=create or update)
 * - Map Java objects to database records
 * - Handle primary key generation
 *
 * Key Annotations Used:
 * - @Entity: Marks this class as a JPA entity (database table)
 * - @Table: Specifies the table name in the database
 * - @Id: Marks the primary key field
 * - @GeneratedValue: Configures auto-generation of ID values
 * - @Column: Maps fields to table columns
 *
 * Implements Serializable to allow object state persistence.
 */
@Entity
@Table(name = "employee_details")
public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Primary key with auto-generation strategy.
     * The database will automatically generate unique IDs.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer employeeId;

    /**
     * Employee name column.
     */
    @Column(name = "employee_name")
    private String employeeName;

    /**
     * Employee email column.
     */
    @Column(name = "employee_email")
    private String employeeEmail;

    /**
     * Employee address column.
     */
    @Column(name = "address")
    private String address;

    // =====================
    // Constructors
    // =====================

    /**
     * Default no-args constructor required by JPA.
     */
    public Employee() {
    }

    /**
     * Constructor with all fields except ID (ID is auto-generated).
     *
     * @param employeeName  The employee's name
     * @param employeeEmail The employee's email
     * @param address       The employee's address
     */
    public Employee(String employeeName, String employeeEmail, String address) {
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.address = address;
    }

    /**
     * Constructor with all fields including ID.
     *
     * @param employeeId    The employee's ID
     * @param employeeName  The employee's name
     * @param employeeEmail The employee's email
     * @param address       The employee's address
     */
    public Employee(Integer employeeId, String employeeName, String employeeEmail, String address) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.address = address;
    }

    // =====================
    // Getters and Setters
    // =====================

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public void setEmployeeEmail(String employeeEmail) {
        this.employeeEmail = employeeEmail;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // =====================
    // toString Method
    // =====================

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", employeeEmail='" + employeeEmail + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
