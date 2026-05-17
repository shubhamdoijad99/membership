package com.firstclub.discount.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record ApplyDiscountRequest(
        @NotBlank String userId,
        @NotBlank String styleId,
        @NotBlank String styleName,
        @NotBlank String category,
        @NotNull BigDecimal basePrice,
        @NotBlank String currency,
        boolean hasActiveMembership,
        String tierLevel,
        String tierDisplayName,
        List<BenefitInput> benefits
) {}
