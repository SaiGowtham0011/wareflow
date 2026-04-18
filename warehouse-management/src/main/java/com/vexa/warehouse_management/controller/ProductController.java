package com.vexa.warehouse_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vexa.warehouse_management.Model.Product;
import com.vexa.warehouse_management.Model.Category;
import com.vexa.warehouse_management.Service.ProductService;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // Add product
    @PostMapping("/addproducts") 
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    // Get all products
    @GetMapping("/getproducts")
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // Get products by client
    @GetMapping("/client/{clientId}")
    public List<Product> getProductsByClient(@PathVariable Long clientId) {
        return service.getProductsByClient(clientId);
    }

    // Get products by category for a client
    @GetMapping("/client/{clientId}/category/{category}")
    public List<Product> getProductsByCategory(
            @PathVariable Long clientId,
            @PathVariable Category category) {
        return service.getProductsByCategory(clientId, category);
    }

    // Get product by SKU
    @GetMapping("/sku/{sku}")
    public Product getProductBySku(@PathVariable String sku) {
        return service.getProductBySku(sku);
    }

    // Update product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public Product deleteProduct(@PathVariable Long id) {
        return service.deleteProduct(id);
    }

    // Get products below reorder level for a client
    @GetMapping("/client/{clientId}/low-stock")
    public List<Product> getProductsBelowReorderLevel(@PathVariable Long clientId) {
        return service.getProductsBelowReorderLevel(clientId);
    }
}