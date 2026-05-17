package com.firstclub.membership.domain;

import java.time.Instant;
import java.util.UUID;

public class UserMembership {

    private final String id;
    private final String userId;
    private final String planId;
    private TierLevel tierLevel;
    private SubscriptionStatus status;
    private final Instant subscribedAt;
    private Instant expiresAt;
    private Instant cancelledAt;

    public UserMembership(String userId, String planId, TierLevel tierLevel, Instant subscribedAt, Instant expiresAt) {
        this.id = UUID.randomUUID().toString();
        this.userId = userId;
        this.planId = planId;
        this.tierLevel = tierLevel;
        this.status = SubscriptionStatus.ACTIVE;
        this.subscribedAt = subscribedAt;
        this.expiresAt = expiresAt;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getPlanId() {
        return planId;
    }

    public TierLevel getTierLevel() {
        return tierLevel;
    }

    public void setTierLevel(TierLevel tierLevel) {
        this.tierLevel = tierLevel;
    }

    public SubscriptionStatus getStatus() {
        return status;
    }

    public void setStatus(SubscriptionStatus status) {
        this.status = status;
    }

    public Instant getSubscribedAt() {
        return subscribedAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Instant getCancelledAt() {
        return cancelledAt;
    }

    public void setCancelledAt(Instant cancelledAt) {
        this.cancelledAt = cancelledAt;
    }

    public boolean isActive() {
        return status == SubscriptionStatus.ACTIVE && expiresAt.isAfter(Instant.now());
    }
}
