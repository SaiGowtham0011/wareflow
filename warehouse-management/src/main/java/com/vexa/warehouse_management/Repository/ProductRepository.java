package com.vexa.warehouse_management.Repository;

import com.vexa.warehouse_management.Model.Product;
import com.vexa.warehouse_management.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Get all products of a client
    List<Product> findByClientId(Long clientId);

    // Get products by category for a client
    List<Product> findByClientIdAndCategory(Long clientId, Category category);

    // Find product by SKU
    Product findBySku(String sku);

    @Query("SELECT p FROM Product p WHERE p.quantity <= p.reorderLevel AND p.client.id = :clientId")
    List<Product> findProductsBelowReorderLevel(Long clientId);

    // Get products below reorder level
    List<Product> findByQuantityLessThanEqualAndClientId(int quantity, Long clientId);
}