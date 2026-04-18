package com.vexa.warehouse_management.Service;

import java.util.List;

import com.vexa.warehouse_management.Model.Product;
import com.vexa.warehouse_management.Model.Category;

public interface ProductService {

    // Add product
    Product addProduct(Product product);

    // Get all products
    List<Product> getAllProducts();

    // Get products by client (company)
    List<Product> getProductsByClient(Long clientId);

    // Get products by category for a client
    List<Product> getProductsByCategory(Long clientId, Category category);

    // Get product using SKU
    Product getProductBySku(String sku);

    // Update product
    Product updateProduct(Long id, Product product);

    // Delete product
    Product deleteProduct(Long id);

    // Low stock (custom threshold)
    //List<Product> getLowStockProducts(int quantity);

    // Products below reorder level (for a client)
    List<Product> getProductsBelowReorderLevel(Long clientId);
}