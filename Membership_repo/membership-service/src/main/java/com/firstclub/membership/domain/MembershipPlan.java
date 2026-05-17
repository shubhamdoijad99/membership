package com.firstclub.membership.domain;

import java.math.BigDecimal;

public record MembershipPlan(
        String id,
        String name,
        PlanDuration duration,
        BigDecimal price,
        String currency,
        boolean active
) {}
