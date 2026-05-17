package com.firstclub.pricing.client.dto;

import java.math.BigDecimal;
import java.util.List;

public record ApplyDiscountResponseDto(
        String userId,
        String styleId,
        String styleName,
        String category,
        String currency,
        BigDecimal basePrice,
        BigDecimal totalDiscount,
        BigDecimal finalPrice,
        boolean membershipApplied,
        String tierLevel,
        List<AppliedDiscountLineDto> appliedDiscounts
) {}
