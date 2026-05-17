package com.firstclub.membership.repository;

import com.firstclub.membership.domain.UserMembership;

import java.util.Optional;

public interface UserMembershipRepository {

    UserMembership save(UserMembership membership);

    Optional<UserMembership> findActiveByUserId(String userId);

    Optional<UserMembership> findById(String membershipId);
}
