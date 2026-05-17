package com.firstclub.pricing.client.dto;

import java.math.BigDecimal;
import java.util.List;

public record ApplyDiscountRequestDto(
        String userId,
        String styleId,
        String styleName,
        String category,
        BigDecimal basePrice,
        String currency,
        boolean hasActiveMembership,
        String tierLevel,
        String tierDisplayName,
        List<BenefitDto> benefits
) {}
