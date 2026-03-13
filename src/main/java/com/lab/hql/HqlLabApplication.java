package com.lab.hql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * HqlLabApplication
 *
 * Entry point for the Spring Boot application.
 * On startup:
 *   1. DataSeeder runs first   → inserts 8 Product records
 *   2. HQLDemoRunner runs next → executes all HQL queries (Tasks 3–9)
 *
 * H2 Console: http://localhost:8080/h2-console
 * JDBC URL  : jdbc:h2:mem:hqllab
 * Username  : varsha  |  Password: varsha
 */
@SpringBootApplication
public class HqlLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(HqlLabApplication.class, args);
    }
}
