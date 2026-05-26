package com.example.b3.repository;

import com.example.b3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :quantity WHERE p.sku = :sku")
    int increaseQuantity(@Param("sku") String sku, @Param("quantity") Long quantity);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku")
    int decreaseQuantity(@Param("sku") String sku, @Param("quantity") Long quantity);

    @Query("SELECT p FROM Product p WHERE p.quantity < 5")
    List<Product> findProductsWithLowStock();
}
