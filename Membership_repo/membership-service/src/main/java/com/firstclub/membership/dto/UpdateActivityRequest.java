package com.firstclub.membership.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.Set;

public record UpdateActivityRequest(
        @NotBlank String userId,
        @NotNull Integer totalOrderCount,
        @NotNull BigDecimal monthlyOrderValue,
        Set<String> cohorts
) {}
