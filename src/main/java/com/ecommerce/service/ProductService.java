package com.ecommerce.service;

import com.ecommerce.model.entity.Product;
import com.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // Get all active products with pagination
    public Page<Product> getAllActiveProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return productRepository.findByIsActiveTrue(pageable);
    }

    // Search products by name
    public Page<Product> searchByName(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    // Filter by category
    public Page<Product> getProductsByCategory(Integer categoryId, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return productRepository.findByCategoryId(categoryId, pageable);
    }

    // Filter by price range
    public Page<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findByPriceRange(min, max, pageable);
    }

    // Get product by id with category
    public Product getProductById(Integer id) {
        return productRepository.findByIdWithCategory(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // Add new product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Update product
    public Product updateProduct(Integer id, Product updatedProduct) {
        Product product = getProductById(id);

        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setStock(updatedProduct.getStock());
        product.setCategory(updatedProduct.getCategory());
        product.setImageUrl(updatedProduct.getImageUrl());
        product.setIsActive(updatedProduct.getIsActive());

        return productRepository.save(product);
    }

    // Soft delete 
    public void deactivateProduct(Integer id) {
        Product product = getProductById(id);
        product.setIsActive(false);
        productRepository.save(product);
    }

    // Inventory logic used in OrderService
    public void decreaseStock(Product product, Integer quantity) {
        product.decreaseStock(quantity);
        productRepository.save(product);
    }

    public void increaseStock(Product product, Integer quantity) {
        product.increaseStock(quantity);
        productRepository.save(product);
    }

    // Products in stock
    public List<Product> getProductsInStock() {
        return productRepository.findByStockGreaterThan(0);
    }
}