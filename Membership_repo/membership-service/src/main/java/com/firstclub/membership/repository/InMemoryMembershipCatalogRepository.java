package com.firstclub.membership.repository;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.TierLevel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class InMemoryMembershipCatalogRepository implements MembershipCatalogRepository {

    private final Map<String, MembershipPlan> plans = new ConcurrentHashMap<>();
    private final Map<TierLevel, MembershipTier> tiers = new ConcurrentHashMap<>();

    public void savePlan(MembershipPlan plan) {
        plans.put(plan.id(), plan);
    }

    public void saveTier(MembershipTier tier) {
        tiers.put(tier.level(), tier);
    }

    @Override
    public List<MembershipPlan> findAllActivePlans() {
        return plans.values().stream()
                .filter(MembershipPlan::active)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<MembershipPlan> findPlanById(String planId) {
        return Optional.ofNullable(plans.get(planId));
    }

    @Override
    public List<MembershipTier> findAllActiveTiers() {
        return tiers.values().stream()
                .filter(MembershipTier::active)
                .sorted((a, b) -> Integer.compare(a.level().getRank(), b.level().getRank()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<MembershipTier> findTierByLevel(TierLevel level) {
        return Optional.ofNullable(tiers.get(level));
    }
}
