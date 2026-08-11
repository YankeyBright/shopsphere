package com.shopsphere.catalog_service.model;

import java.math.BigDecimal;

public record Product(
    String id,
    String name,
    String category,
    BigDecimal price,
    String description
) {}
