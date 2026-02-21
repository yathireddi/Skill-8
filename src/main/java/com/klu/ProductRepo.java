package com.klu;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    // Existing
    List<Product> findByCategory(String category);

    List<Product> findByCategoryAndPriceGreaterThan(String category, double price);

    List<Product> findByPriceBetween(long min, long max);

    // ---------------- NEW DERIVED QUERIES ----------------

    // OR
    List<Product> findByCategoryOrName(String category, String name);

    // LIKE
    List<Product> findByNameLike(String pattern);

    // GreaterThan
    List<Product> findByPriceGreaterThan(double price);

    // Count
    long countByCategory(String category);

    // Exists
    boolean existsByName(String name);

    // Delete
    @Transactional
    void deleteByName(String name);

    // JPQL Sorting
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();
    Optional<Product> findByName(String name);
}
