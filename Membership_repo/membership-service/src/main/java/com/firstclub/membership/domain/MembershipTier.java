package com.firstclub.membership.domain;

import java.util.List;

public record MembershipTier(
        String id,
        TierLevel level,
        String displayName,
        List<Benefit> benefits,
        boolean active
) {}
