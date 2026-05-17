package com.firstclub.membership.repository;

import com.firstclub.membership.domain.SubscriptionStatus;
import com.firstclub.membership.domain.UserMembership;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserMembershipRepository implements UserMembershipRepository {

    private final Map<String, UserMembership> byId = new ConcurrentHashMap<>();
    private final Map<String, String> activeByUserId = new ConcurrentHashMap<>();

    @Override
    public UserMembership save(UserMembership membership) {
        byId.put(membership.getId(), membership);
        if (membership.getStatus() == SubscriptionStatus.ACTIVE) {
            activeByUserId.put(membership.getUserId(), membership.getId());
        } else {
            activeByUserId.remove(membership.getUserId(), membership.getId());
        }
        return membership;
    }

    @Override
    public Optional<UserMembership> findActiveByUserId(String userId) {
        return Optional.ofNullable(activeByUserId.get(userId))
                .flatMap(this::findById)
                .filter(UserMembership::isActive);
    }

    @Override
    public Optional<UserMembership> findById(String membershipId) {
        return Optional.ofNullable(byId.get(membershipId));
    }
}
