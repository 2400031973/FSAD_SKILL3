package com.lab.hql.runner;

import com.lab.hql.entity.Product;
import com.lab.hql.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * HQLDemoRunner
 *
 * Executes all HQL queries (Tasks 3–9) after data seeding
 * and prints formatted output to the console.
 *
 * Run order: DataSeeder (Order 1) → HQLDemoRunner (Order 2)
 */
@Component
@Order(2)
public class HQLDemoRunner implements CommandLineRunner {

    @Autowired
    private ProductService productService;

    @Override
    public void run(String... args) throws Exception {

        printBanner("HQL LAB - Sorting, Pagination & Aggregates");

        // =====================================================
        // TASK 3a: Sort by Price ASCENDING
        // =====================================================
        printSection("TASK 3a: All Products Sorted by Price (ASC)");
        List<Product> priceAsc = productService.getProductsSortedByPriceAsc();
        priceAsc.forEach(p -> System.out.println("  " + p));

        // =====================================================
        // TASK 3b: Sort by Price DESCENDING
        // =====================================================
        printSection("TASK 3b: All Products Sorted by Price (DESC)");
        List<Product> priceDesc = productService.getProductsSortedByPriceDesc();
        priceDesc.forEach(p -> System.out.println("  " + p));

        // =====================================================
        // TASK 4: Sort by Quantity DESCENDING
        // =====================================================
        printSection("TASK 4: Products Sorted by Quantity (Highest First)");
        List<Product> qtyDesc = productService.getProductsSortedByQuantityDesc();
        qtyDesc.forEach(p -> System.out.printf("  %-25s | Qty: %d%n", p.getName(), p.getQuantity()));

        // =====================================================
        // TASK 5a: Pagination - First 3 Products
        // =====================================================
        printSection("TASK 5a: Pagination - First Page (Records 1–3)");
        List<Product> page1 = productService.getFirstPage();
        page1.forEach(p -> System.out.println("  " + p));

        // =====================================================
        // TASK 5b: Pagination - Next 3 Products
        // =====================================================
        printSection("TASK 5b: Pagination - Second Page (Records 4–6)");
        List<Product> page2 = productService.getSecondPage();
        page2.forEach(p -> System.out.println("  " + p));

        // =====================================================
        // TASK 6a: COUNT - Total Products
        // =====================================================
        printSection("TASK 6a: COUNT - Total Number of Products");
        Long total = productService.getTotalProductCount();
        System.out.println("  Total Products: " + total);

        // =====================================================
        // TASK 6b: COUNT - Products where quantity > 0
        // =====================================================
        printSection("TASK 6b: COUNT - Products In Stock (quantity > 0)");
        Long inStock = productService.getInStockProductCount();
        System.out.println("  Products In Stock: " + inStock);

        // =====================================================
        // TASK 6c: COUNT - Grouped by Description
        // =====================================================
        printSection("TASK 6c: COUNT - Products Grouped by Description");
        List<Object[]> countByDesc = productService.getProductCountByDescription();
        System.out.printf("  %-20s | %s%n", "Description", "Count");
        System.out.println("  " + "-".repeat(35));
        for (Object[] row : countByDesc) {
            System.out.printf("  %-20s | %d%n", row[0], row[1]);
        }

        // =====================================================
        // TASK 6d: MIN and MAX Price
        // =====================================================
        printSection("TASK 6d: MIN and MAX Price");
        Object[] minMax = productService.getMinMaxPrice();
        System.out.printf("  Minimum Price: %.2f%n", minMax[0]);
        System.out.printf("  Maximum Price: %.2f%n", minMax[1]);

        // =====================================================
        // TASK 7: GROUP BY Description
        // =====================================================
        printSection("TASK 7: GROUP BY Description (with Count & Avg Price)");
        List<Object[]> grouped = productService.getProductsGroupedByDescription();
        System.out.printf("  %-20s | %-8s | %s%n", "Description", "Count", "Avg Price");
        System.out.println("  " + "-".repeat(48));
        for (Object[] row : grouped) {
            System.out.printf("  %-20s | %-8d | %.2f%n", row[0], row[1], row[2]);
        }

        // =====================================================
        // TASK 8: WHERE - Price Range Filter (5000 to 80000)
        // =====================================================
        printSection("TASK 8: WHERE - Products with Price between 5000 and 80000");
        List<Product> rangeProducts = productService.getProductsByPriceRange(5000.0, 80000.0);
        rangeProducts.forEach(p -> System.out.printf("  %-25s | Price: %.2f%n", p.getName(), p.getPrice()));

        // =====================================================
        // TASK 9a: LIKE - Names starting with "A"
        // =====================================================
        printSection("TASK 9a: LIKE - Names Starting with 'A'");
        List<Product> startA = productService.getByNameStartingWith("A");
        startA.forEach(p -> System.out.println("  " + p.getName()));

        // =====================================================
        // TASK 9b: LIKE - Names ending with "se"
        // =====================================================
        printSection("TASK 9b: LIKE - Names Ending with 'se'");
        List<Product> endSe = productService.getByNameEndingWith("se");
        endSe.forEach(p -> System.out.println("  " + p.getName()));

        // =====================================================
        // TASK 9c: LIKE - Names containing "on"
        // =====================================================
        printSection("TASK 9c: LIKE - Names Containing 'on'");
        List<Product> containOn = productService.getByNameContaining("on");
        containOn.forEach(p -> System.out.println("  " + p.getName()));

        // =====================================================
        // TASK 9d: Names with exact length = 12 characters
        // =====================================================
        printSection("TASK 9d: Names with Exact Length of 12 Characters");
        List<Product> length12 = productService.getByNameLength(12);
        if (length12.isEmpty()) {
            System.out.println("  (No products found with name length = 12)");
        } else {
            length12.forEach(p -> System.out.printf("  '%s' (length=%d)%n", p.getName(), p.getName().length()));
        }

        printBanner("HQL LAB COMPLETE");
    }

    // ===== Helper print methods =====

    private void printBanner(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60) + "\n");
    }

    private void printSection(String title) {
        System.out.println("\n--- " + title + " ---");
    }
}
