package com.shopsphere.catalog_service.controller;

import com.shopsphere.catalog_service.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class CatalogController {

    private final List<Product> sampleProducts = List.of(
            new Product("prod-1", "Wireless Headphones", "Electronics", new BigDecimal("149.99"), "Premium noise cancelling headphones"),
            new Product("prod-2", "Mechanical Keyboard", "Electronics", new BigDecimal("99.95"), "RGB mechanical gaming keyboard with tactile switches"),
            new Product("prod-3", "Ergonomic Chair", "Furniture", new BigDecimal("249.50"), "Adjustable office chair with lumbar support"),
            new Product("prod-4", "Smart Watch", "Electronics", new BigDecimal("199.00"), "Fitness and health tracking smart watch"),
            new Product("prod-5", "Stainless Steel Bottle", "Accessories", new BigDecimal("25.00"), "Insulated 1L water bottle"),
            new Product("prod-6", "Running Shoes", "Footwear", new BigDecimal("85.99"), "Lightweight breathable running shoes"),
            new Product("prod-7", "Backpack", "Accessories", new BigDecimal("49.99"), "Durable water-resistant laptop backpack"),
            new Product("prod-8", "Coffee Maker", "Appliances", new BigDecimal("79.90"), "Programmable drip coffee maker")
    );

    @GetMapping("/api/products")
    public List<Product> getProducts() {
        return sampleProducts;
    }
}
