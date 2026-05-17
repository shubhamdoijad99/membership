package com.firstclub.membership.repository;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.TierLevel;

import java.util.List;
import java.util.Optional;

public interface MembershipCatalogRepository {

    List<MembershipPlan> findAllActivePlans();

    Optional<MembershipPlan> findPlanById(String planId);

    List<MembershipTier> findAllActiveTiers();

    Optional<MembershipTier> findTierByLevel(TierLevel level);
}
