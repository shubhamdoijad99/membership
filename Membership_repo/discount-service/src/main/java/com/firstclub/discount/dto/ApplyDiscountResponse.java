package com.firstclub.discount.dto;

import java.math.BigDecimal;
import java.util.List;

public record ApplyDiscountResponse(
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
        List<AppliedDiscountLine> appliedDiscounts
) {}
