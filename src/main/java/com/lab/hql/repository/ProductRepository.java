package com.lab.hql.repository;

import com.lab.hql.entity.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * ProductRepository
 *
 * Contains all HQL queries for:
 *  - Sorting (Task 3, 4)
 *  - Pagination (Task 5)
 *  - Aggregate Functions (Task 6)
 *  - GROUP BY (Task 7)
 *  - WHERE / Range Filter (Task 8)
 *  - LIKE patterns (Task 9)
 */
@Repository
public class ProductRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // =========================================================
    // TASK 3a: Sort all products by price ASCENDING
    // =========================================================
    public List<Product> findAllSortedByPriceAsc() {
        String hql = "FROM Product p ORDER BY p.price ASC";
        return entityManager.createQuery(hql, Product.class).getResultList();
    }

    // =========================================================
    // TASK 3b: Sort all products by price DESCENDING
    // =========================================================
    public List<Product> findAllSortedByPriceDesc() {
        String hql = "FROM Product p ORDER BY p.price DESC";
        return entityManager.createQuery(hql, Product.class).getResultList();
    }

    // =========================================================
    // TASK 4: Sort products by quantity DESCENDING (highest first)
    // =========================================================
    public List<Product> findAllSortedByQuantityDesc() {
        String hql = "FROM Product p ORDER BY p.quantity DESC";
        return entityManager.createQuery(hql, Product.class).getResultList();
    }

    // =========================================================
    // TASK 5a: Pagination - First 3 products
    // =========================================================
    public List<Product> findFirstPage() {
        String hql = "FROM Product p ORDER BY p.id ASC";
        return entityManager.createQuery(hql, Product.class)
                .setFirstResult(0)   // Start from index 0
                .setMaxResults(3)    // Limit to 3 records
                .getResultList();
    }

    // =========================================================
    // TASK 5b: Pagination - Next 3 products (page 2)
    // =========================================================
    public List<Product> findSecondPage() {
        String hql = "FROM Product p ORDER BY p.id ASC";
        return entityManager.createQuery(hql, Product.class)
                .setFirstResult(3)   // Skip first 3 records
                .setMaxResults(3)    // Limit to next 3
                .getResultList();
    }

    // =========================================================
    // TASK 6a: COUNT - Total number of products
    // =========================================================
    public Long countAllProducts() {
        String hql = "SELECT COUNT(p) FROM Product p";
        return entityManager.createQuery(hql, Long.class).getSingleResult();
    }

    // =========================================================
    // TASK 6b: COUNT - Products where quantity > 0
    // =========================================================
    public Long countProductsInStock() {
        String hql = "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0";
        return entityManager.createQuery(hql, Long.class).getSingleResult();
    }

    // =========================================================
    // TASK 6c: COUNT - Products grouped by description
    // =========================================================
    public List<Object[]> countProductsGroupedByDescription() {
        String hql = "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description";
        return entityManager.createQuery(hql, Object[].class).getResultList();
    }

    // =========================================================
    // TASK 6d: MIN and MAX price
    // =========================================================
    public Object[] findMinMaxPrice() {
        String hql = "SELECT MIN(p.price), MAX(p.price) FROM Product p";
        return (Object[]) entityManager.createQuery(hql).getSingleResult();
    }

    // =========================================================
    // TASK 7: GROUP BY description
    // =========================================================
    public List<Object[]> groupProductsByDescription() {
        String hql = "SELECT p.description, COUNT(p), AVG(p.price) " +
                     "FROM Product p GROUP BY p.description ORDER BY p.description ASC";
        return entityManager.createQuery(hql, Object[].class).getResultList();
    }

    // =========================================================
    // TASK 8: WHERE - Filter products within a price range
    // =========================================================
    public List<Product> findProductsByPriceRange(Double minPrice, Double maxPrice) {
        String hql = "FROM Product p WHERE p.price >= :minPrice AND p.price <= :maxPrice ORDER BY p.price ASC";
        return entityManager.createQuery(hql, Product.class)
                .setParameter("minPrice", minPrice)
                .setParameter("maxPrice", maxPrice)
                .getResultList();
    }

    // =========================================================
    // TASK 9a: LIKE - Names STARTING with given letters (prefix)
    // =========================================================
    public List<Product> findByNameStartingWith(String prefix) {
        String hql = "FROM Product p WHERE p.name LIKE :pattern ORDER BY p.name ASC";
        return entityManager.createQuery(hql, Product.class)
                .setParameter("pattern", prefix + "%")
                .getResultList();
    }

    // =========================================================
    // TASK 9b: LIKE - Names ENDING with given letters (suffix)
    // =========================================================
    public List<Product> findByNameEndingWith(String suffix) {
        String hql = "FROM Product p WHERE p.name LIKE :pattern ORDER BY p.name ASC";
        return entityManager.createQuery(hql, Product.class)
                .setParameter("pattern", "%" + suffix)
                .getResultList();
    }

    // =========================================================
    // TASK 9c: LIKE - Names CONTAINING a substring anywhere
    // =========================================================
    public List<Product> findByNameContaining(String substring) {
        String hql = "FROM Product p WHERE p.name LIKE :pattern ORDER BY p.name ASC";
        return entityManager.createQuery(hql, Product.class)
                .setParameter("pattern", "%" + substring + "%")
                .getResultList();
    }

    // =========================================================
    // TASK 9d: Names with an EXACT character length
    // =========================================================
    public List<Product> findByNameLength(int length) {
        String hql = "FROM Product p WHERE LENGTH(p.name) = :len ORDER BY p.name ASC";
        return entityManager.createQuery(hql, Product.class)
                .setParameter("len", length)
                .getResultList();
    }
}
