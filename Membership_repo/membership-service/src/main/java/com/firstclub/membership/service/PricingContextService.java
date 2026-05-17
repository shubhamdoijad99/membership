package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.UserMembership;
import com.firstclub.membership.dto.PricingContextResponse;
import com.firstclub.membership.repository.MembershipCatalogRepository;
import com.firstclub.membership.repository.UserMembershipRepository;
import org.springframework.stereotype.Service;

@Service
public class PricingContextService {

    private final UserMembershipRepository membershipRepository;
    private final MembershipCatalogRepository catalogRepository;

    public PricingContextService(
            UserMembershipRepository membershipRepository,
            MembershipCatalogRepository catalogRepository) {
        this.membershipRepository = membershipRepository;
        this.catalogRepository = catalogRepository;
    }

    public PricingContextResponse getPricingContext(String userId) {
        return membershipRepository.findActiveByUserId(userId)
                .filter(UserMembership::isActive)
                .map(membership -> {
                    MembershipTier tier = catalogRepository.findTierByLevel(membership.getTierLevel()).orElse(null);
                    return new PricingContextResponse(
                            userId,
                            true,
                            membership.getTierLevel(),
                            tier != null ? tier.displayName() : membership.getTierLevel().name(),
                            tier != null ? tier.benefits() : java.util.List.of()
                    );
                })
                .orElseGet(() -> PricingContextResponse.noMembership(userId));
    }
}
