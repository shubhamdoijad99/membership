package com.firstclub.membership.dto;

import com.firstclub.membership.domain.Benefit;
import com.firstclub.membership.domain.TierLevel;

import java.util.List;

public record PricingContextResponse(
        String userId,
        boolean hasActiveMembership,
        TierLevel tierLevel,
        String tierDisplayName,
        List<Benefit> benefits
) {
    public static PricingContextResponse noMembership(String userId) {
        return new PricingContextResponse(userId, false, null, null, List.of());
    }
}
