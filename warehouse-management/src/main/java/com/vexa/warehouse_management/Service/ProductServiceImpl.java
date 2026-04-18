package com.vexa.warehouse_management.Service;

import java.util.List;

import com.vexa.warehouse_management.Model.Client;
import com.vexa.warehouse_management.Repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vexa.warehouse_management.Model.Product;
import com.vexa.warehouse_management.Model.Category;
import com.vexa.warehouse_management.Repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;
    @Autowired
    private ClientRepository clientRepository;

    // Add product
    @Override
    public Product addProduct(Product product) {
        // Better debug logging
        if (product.getClient() == null) {
            System.out.println("❌ Jackson failed to map the 'client' field entirely.");
        } else {
            System.out.println("🔍 Client Object Found. ID is: " + product.getClient().getId());
        }

        if (product.getClient() == null || product.getClient().getId() == null) {
            throw new RuntimeException("Client ID missing ❌");
        }

        Client client = clientRepository.findById(product.getClient().getId())
                .orElseThrow(() -> new RuntimeException("Client not found in DB ❌"));

        product.setClient(client);
        return repository.save(product);
    }

    // Get all products
    @Override
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Get products by client
    @Override
    public List<Product> getProductsByClient(Long clientId) {
        List<Product> products = repository.findByClientId(clientId);
        if (products.isEmpty()) {
            throw new RuntimeException("No products found for client id: " + clientId);
        }
        return products;
    }

    // Get products by category
    @Override
    public List<Product> getProductsByCategory(Long clientId, Category category) {
        List<Product> products = repository.findByClientIdAndCategory(clientId, category);
        if (products.isEmpty()) {
            throw new RuntimeException("No products found for given category");
        }
        return products;
    }

    // Get product by SKU
    @Override
    public Product getProductBySku(String sku) {
        Product product = repository.findBySku(sku);
        if (product == null) {
            throw new RuntimeException("Product not found with SKU: " + sku);
        }
        return product;
    }

    // Update product
    @Override
    public Product updateProduct(Long id, Product product) {
        Product existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        existing.setProductName(product.getProductName());
        existing.setSku(product.getSku());
        existing.setCategory(product.getCategory());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        existing.setReorderLevel(product.getReorderLevel());
        existing.setClient(product.getClient());

        return repository.save(existing);
    }

    // Delete product
    @Override
    public Product deleteProduct(Long id) {
        Product existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        repository.delete(existing);
        return existing;
    }

    // Low stock products
   /* @Override
    public List<Product> getLowStockProducts(int quantity) {
        List<Product> products = repository.findByQuantityLessThanEqual(quantity);
        if (products.isEmpty()) {
            throw new RuntimeException("No low stock products found");
        }
        return products;
    }*/

    // Products below reorder level (important WMS feature 🔥)
    @Override
    public List<Product> getProductsBelowReorderLevel(Long clientId) {
        List<Product> products = repository
                .findByQuantityLessThanEqualAndClientId(10, clientId); // static threshold
        if (products.isEmpty()) {
            throw new RuntimeException("No products below reorder level");
        }
        return products;
    }
}