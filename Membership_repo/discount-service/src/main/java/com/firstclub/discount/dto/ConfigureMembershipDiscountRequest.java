package com.firstclub.discount.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record ConfigureMembershipDiscountRequest(
        @NotEmpty List<@Valid BenefitInput> discounts
) {}
