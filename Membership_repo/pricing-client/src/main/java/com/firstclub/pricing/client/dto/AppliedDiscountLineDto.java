package com.firstclub.pricing.client.dto;

import java.math.BigDecimal;

public record AppliedDiscountLineDto(
        String type,
        String description,
        BigDecimal amount
) {}
