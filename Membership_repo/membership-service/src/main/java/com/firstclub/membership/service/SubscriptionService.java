package com.firstclub.membership.service;

import com.firstclub.membership.criteria.TierEvaluationEngine;
import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.SubscriptionStatus;
import com.firstclub.membership.domain.TierLevel;
import com.firstclub.membership.domain.UserActivitySnapshot;
import com.firstclub.membership.domain.UserMembership;
import com.firstclub.membership.dto.MembershipStatusResponse;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.TierChangeRequest;
import com.firstclub.membership.exception.MembershipException;
import com.firstclub.membership.repository.MembershipCatalogRepository;
import com.firstclub.membership.repository.UserActivityRepository;
import com.firstclub.membership.repository.UserMembershipRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class SubscriptionService {

    private final MembershipCatalogRepository catalogRepository;
    private final UserMembershipRepository membershipRepository;
    private final UserActivityRepository activityRepository;
    private final TierEvaluationEngine tierEvaluationEngine;
    private final ConcurrentHashMap<String, ReentrantLock> userLocks = new ConcurrentHashMap<>();

    public SubscriptionService(
            MembershipCatalogRepository catalogRepository,
            UserMembershipRepository membershipRepository,
            UserActivityRepository activityRepository,
            TierEvaluationEngine tierEvaluationEngine) {
        this.catalogRepository = catalogRepository;
        this.membershipRepository = membershipRepository;
        this.activityRepository = activityRepository;
        this.tierEvaluationEngine = tierEvaluationEngine;
    }

    public MembershipStatusResponse subscribe(SubscribeRequest request) {
        return withUserLock(request.userId(), () -> {
            membershipRepository.findActiveByUserId(request.userId()).ifPresent(existing -> {
                throw new MembershipException("User already has an active membership");
            });

            MembershipPlan plan = catalogRepository.findPlanById(request.planId())
                    .filter(MembershipPlan::active)
                    .orElseThrow(() -> new MembershipException("Invalid or inactive plan: " + request.planId()));

            TierLevel tier = resolveTier(request.userId(), request.tierLevel());
            validateTierExists(tier);

            Instant now = Instant.now();
            Instant expiresAt = plan.duration().addTo(now);
            UserMembership membership = new UserMembership(request.userId(), plan.id(), tier, now, expiresAt);
            membershipRepository.save(membership);

            return buildStatusResponse(membership);
        });
    }

    public MembershipStatusResponse upgradeTier(String userId, TierChangeRequest request) {
        return changeTier(userId, request.tierLevel(), true);
    }

    public MembershipStatusResponse downgradeTier(String userId, TierChangeRequest request) {
        return changeTier(userId, request.tierLevel(), false);
    }

    public MembershipStatusResponse cancel(String userId) {
        return withUserLock(userId, () -> {
            UserMembership membership = getActiveMembership(userId);
            membership.setStatus(SubscriptionStatus.CANCELLED);
            membership.setCancelledAt(Instant.now());
            membershipRepository.save(membership);
            return buildStatusResponse(membership);
        });
    }

    public MembershipStatusResponse getStatus(String userId) {
        UserMembership membership = membershipRepository.findActiveByUserId(userId)
                .orElseThrow(() -> new MembershipException("No active membership for user: " + userId));
        expireIfNeeded(membership);
        return buildStatusResponse(membership);
    }

    public MembershipStatusResponse recalculateTier(String userId) {
        return withUserLock(userId, () -> {
            UserMembership membership = getActiveMembership(userId);
            TierLevel eligible = tierEvaluationEngine.evaluateEligibleTier(getActivity(userId));
            if (eligible.getRank() > membership.getTierLevel().getRank()) {
                membership.setTierLevel(eligible);
                membershipRepository.save(membership);
            }
            return buildStatusResponse(membership);
        });
    }

    private MembershipStatusResponse changeTier(String userId, TierLevel targetTier, boolean upgrade) {
        return withUserLock(userId, () -> {
            UserMembership membership = getActiveMembership(userId);
            validateTierExists(targetTier);

            TierLevel current = membership.getTierLevel();
            if (current == targetTier) {
                throw new MembershipException("Membership is already on tier: " + targetTier);
            }
            if (upgrade && !targetTier.isHigherThan(current)) {
                throw new MembershipException("Target tier must be higher than current for upgrade");
            }
            if (!upgrade && !targetTier.isLowerThan(current)) {
                throw new MembershipException("Target tier must be lower than current for downgrade");
            }

            membership.setTierLevel(targetTier);
            membershipRepository.save(membership);
            return buildStatusResponse(membership);
        });
    }

    private TierLevel resolveTier(String userId, TierLevel requestedTier) {
        TierLevel eligible = tierEvaluationEngine.evaluateEligibleTier(getActivity(userId));
        if (requestedTier.getRank() > eligible.getRank()) {
            throw new MembershipException(
                    "User is not eligible for tier " + requestedTier + ". Eligible tier: " + eligible);
        }
        return requestedTier;
    }

    private UserActivitySnapshot getActivity(String userId) {
        return activityRepository.findByUserId(userId)
                .orElse(new UserActivitySnapshot(userId, 0, java.math.BigDecimal.ZERO, java.util.Set.of()));
    }

    private UserMembership getActiveMembership(String userId) {
        UserMembership membership = membershipRepository.findActiveByUserId(userId)
                .orElseThrow(() -> new MembershipException("No active membership for user: " + userId));
        expireIfNeeded(membership);
        if (!membership.isActive()) {
            throw new MembershipException("Membership has expired or been cancelled");
        }
        return membership;
    }

    private void expireIfNeeded(UserMembership membership) {
        if (membership.getStatus() == SubscriptionStatus.ACTIVE
                && membership.getExpiresAt().isBefore(Instant.now())) {
            membership.setStatus(SubscriptionStatus.EXPIRED);
            membershipRepository.save(membership);
        }
    }

    private void validateTierExists(TierLevel tier) {
        catalogRepository.findTierByLevel(tier)
                .filter(MembershipTier::active)
                .orElseThrow(() -> new MembershipException("Invalid or inactive tier: " + tier));
    }

    private MembershipStatusResponse buildStatusResponse(UserMembership membership) {
        MembershipPlan plan = catalogRepository.findPlanById(membership.getPlanId()).orElse(null);
        MembershipTier tier = catalogRepository.findTierByLevel(membership.getTierLevel()).orElse(null);
        TierLevel eligible = tierEvaluationEngine.evaluateEligibleTier(getActivity(membership.getUserId()));

        return new MembershipStatusResponse(
                membership.getId(),
                membership.getUserId(),
                plan,
                tier,
                membership.getStatus(),
                membership.getSubscribedAt(),
                membership.getExpiresAt(),
                membership.getCancelledAt(),
                membership.isActive(),
                eligible
        );
    }

    private <T> T withUserLock(String userId, java.util.function.Supplier<T> action) {
        ReentrantLock lock = userLocks.computeIfAbsent(userId, id -> new ReentrantLock());
        lock.lock();
        try {
            return action.get();
        } finally {
            lock.unlock();
        }
    }
}
