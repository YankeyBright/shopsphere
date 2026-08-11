package com.shopsphere.bff_desktop.controller;

import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopsphere.bff_desktop.client.CatalogClient;

@RestController
@RequestMapping("/api/bff")
public class BffController {

    private final CatalogClient catalogClient;

    Map<String, Object> response = new HashMap<>();


    public BffController(CatalogClient catalogClient) {
        this.catalogClient = catalogClient;
    }

    @GetMapping("/products")
    public Map<String, Object> getAllProducts() {
        response.put("categories", catalogClient.getAllProducts());
        response.put("products", "this is the bff products");
        response.put("cart", "this is the bff cart");
        response.put("user", "this is the bff user");
        return response;
    }

}
