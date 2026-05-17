package com.firstclub.pricing.client.dto;

import java.math.BigDecimal;

public record StyleDto(
        String id,
        String name,
        String description,
        String category,
        BigDecimal basePrice,
        String currency,
        boolean active
) {}
