package com.firstclub.membership.dto;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.SubscriptionStatus;
import com.firstclub.membership.domain.TierLevel;

import java.time.Instant;

public record MembershipStatusResponse(
        String membershipId,
        String userId,
        MembershipPlan plan,
        MembershipTier tier,
        SubscriptionStatus status,
        Instant subscribedAt,
        Instant expiresAt,
        Instant cancelledAt,
        boolean active,
        TierLevel eligibleTier
) {}
