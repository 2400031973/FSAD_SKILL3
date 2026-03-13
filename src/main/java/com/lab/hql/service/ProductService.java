package com.lab.hql.service;

import com.lab.hql.entity.Product;
import com.lab.hql.repository.ProductRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * ProductService
 * Handles business logic and delegates to ProductRepository.
 * All write operations are wrapped in @Transactional.
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @PersistenceContext
    private EntityManager entityManager;

    // ===== Save product =====
    @Transactional
    public void save(Product product) {
        entityManager.persist(product);
    }

    // ===== Task 3a =====
    @Transactional(readOnly = true)
    public List<Product> getProductsSortedByPriceAsc() {
        return productRepository.findAllSortedByPriceAsc();
    }

    // ===== Task 3b =====
    @Transactional(readOnly = true)
    public List<Product> getProductsSortedByPriceDesc() {
        return productRepository.findAllSortedByPriceDesc();
    }

    // ===== Task 4 =====
    @Transactional(readOnly = true)
    public List<Product> getProductsSortedByQuantityDesc() {
        return productRepository.findAllSortedByQuantityDesc();
    }

    // ===== Task 5a =====
    @Transactional(readOnly = true)
    public List<Product> getFirstPage() {
        return productRepository.findFirstPage();
    }

    // ===== Task 5b =====
    @Transactional(readOnly = true)
    public List<Product> getSecondPage() {
        return productRepository.findSecondPage();
    }

    // ===== Task 6a =====
    @Transactional(readOnly = true)
    public Long getTotalProductCount() {
        return productRepository.countAllProducts();
    }

    // ===== Task 6b =====
    @Transactional(readOnly = true)
    public Long getInStockProductCount() {
        return productRepository.countProductsInStock();
    }

    // ===== Task 6c =====
    @Transactional(readOnly = true)
    public List<Object[]> getProductCountByDescription() {
        return productRepository.countProductsGroupedByDescription();
    }

    // ===== Task 6d =====
    @Transactional(readOnly = true)
    public Object[] getMinMaxPrice() {
        return productRepository.findMinMaxPrice();
    }

    // ===== Task 7 =====
    @Transactional(readOnly = true)
    public List<Object[]> getProductsGroupedByDescription() {
        return productRepository.groupProductsByDescription();
    }

    // ===== Task 8 =====
    @Transactional(readOnly = true)
    public List<Product> getProductsByPriceRange(Double min, Double max) {
        return productRepository.findProductsByPriceRange(min, max);
    }

    // ===== Task 9a =====
    @Transactional(readOnly = true)
    public List<Product> getByNameStartingWith(String prefix) {
        return productRepository.findByNameStartingWith(prefix);
    }

    // ===== Task 9b =====
    @Transactional(readOnly = true)
    public List<Product> getByNameEndingWith(String suffix) {
        return productRepository.findByNameEndingWith(suffix);
    }

    // ===== Task 9c =====
    @Transactional(readOnly = true)
    public List<Product> getByNameContaining(String substring) {
        return productRepository.findByNameContaining(substring);
    }

    // ===== Task 9d =====
    @Transactional(readOnly = true)
    public List<Product> getByNameLength(int length) {
        return productRepository.findByNameLength(length);
    }
}
