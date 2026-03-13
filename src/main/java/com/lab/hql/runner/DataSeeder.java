package com.lab.hql.runner;

import com.lab.hql.entity.Product;
import com.lab.hql.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;



/**
 * DataSeeder
 *
 * Runs on application startup to insert sample Product records.
 * Task 2: Add 5-8 additional Product records into the database.
 */
@Component
@Order(1)
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private ProductService productService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n========== [DataSeeder] Inserting Sample Products ==========\n");

        // 8 products with varied names, descriptions, prices, and quantities
        productService.save(new Product("Apple iPhone 14",   "Electronics", 79999.0, 25));
        productService.save(new Product("Samsung Galaxy S23","Electronics", 69999.0, 18));
        productService.save(new Product("Apple MacBook Air", "Laptops",     112999.0, 10));
        productService.save(new Product("Dell XPS 15",       "Laptops",     135000.0, 7));
        productService.save(new Product("Sony Headphones",   "Accessories", 8999.0,  50));
        productService.save(new Product("Boat Earphones",    "Accessories", 1499.0,  0));   // out of stock
        productService.save(new Product("HP Laser Printer",  "Peripherals", 15999.0, 12));
        productService.save(new Product("Logitech Mouse",    "Peripherals", 2499.0,  35));

        System.out.println("[DataSeeder] 8 products inserted successfully.\n");
    }
}
