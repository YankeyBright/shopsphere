package com.shopsphere.bff_desktop.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "catalog-service")
public interface CatalogClient {

    @GetMapping("/api/products")
    Object getAllProducts();
}
