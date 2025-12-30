package com.example.springdatajpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class.
 *
 * This application demonstrates Spring Data JPA with CrudRepository
 * for performing CRUD operations on Employee entities without writing
 * manual SQL queries.
 *
 * Key Features:
 * - Auto-generated CRUD operations via CrudRepository
 * - Hibernate ORM integration
 * - MySQL database connectivity
 * - Entity-to-table mapping via JPA annotations
 */
@SpringBootApplication
public class SpringDataJpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringDataJpaApplication.class, args);
        System.out.println("===========================================");
        System.out.println("Spring Data JPA Employee CRUD Application");
        System.out.println("Running on: http://localhost:8080");
        System.out.println("===========================================");
    }
}
