package com.firstclub.pricing.client.dto;

import java.util.List;

public record PricingContextDto(
        String userId,
        boolean hasActiveMembership,
        String tierLevel,
        String tierDisplayName,
        List<BenefitDto> benefits
) {}
