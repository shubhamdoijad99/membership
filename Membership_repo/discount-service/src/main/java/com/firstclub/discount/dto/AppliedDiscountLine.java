package com.firstclub.discount.dto;

import java.math.BigDecimal;

public record AppliedDiscountLine(
        String type,
        String description,
        BigDecimal amount
) {}
