package com.firstclub.catalog.domain;

import java.math.BigDecimal;

public record Style(
        String id,
        String name,
        String description,
        String category,
        BigDecimal basePrice,
        String currency,
        boolean active
) {}
