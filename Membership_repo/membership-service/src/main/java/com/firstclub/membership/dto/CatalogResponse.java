package com.firstclub.membership.dto;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipTier;

import java.util.List;

public record CatalogResponse(
        List<MembershipPlan> plans,
        List<MembershipTier> tiers
) {}
