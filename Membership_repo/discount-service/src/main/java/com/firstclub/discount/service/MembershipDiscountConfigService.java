package com.firstclub.discount.service;

import com.firstclub.discount.dto.BenefitInput;
import com.firstclub.discount.dto.ConfigureMembershipDiscountRequest;
import com.firstclub.discount.dto.MembershipDiscountConfigResponse;
import com.firstclub.discount.exception.DiscountException;
import com.firstclub.discount.store.MembershipDiscountConfigStore;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service
public class MembershipDiscountConfigService {

    private final MembershipDiscountConfigStore store;

    public MembershipDiscountConfigService(MembershipDiscountConfigStore store) {
        this.store = store;
    }

    public MembershipDiscountConfigResponse configure(String tierLevel, ConfigureMembershipDiscountRequest request) {
        String normalizedTier = normalizeTier(tierLevel);
        store.put(normalizedTier, request.discounts());
        return new MembershipDiscountConfigResponse(normalizedTier, request.discounts());
    }

    public MembershipDiscountConfigResponse get(String tierLevel) {
        String normalizedTier = normalizeTier(tierLevel);
        List<BenefitInput> discounts = store.findByTier(normalizedTier)
                .orElseThrow(() -> new DiscountException("No discount config for tier: " + normalizedTier));
        return new MembershipDiscountConfigResponse(normalizedTier, discounts);
    }

    public List<MembershipDiscountConfigResponse> listAll() {
        Map<String, List<BenefitInput>> all = store.findAll();
        List<MembershipDiscountConfigResponse> responses = new ArrayList<>();
        all.forEach((tier, discounts) -> responses.add(new MembershipDiscountConfigResponse(tier, discounts)));
        responses.sort(Comparator.comparing(MembershipDiscountConfigResponse::tierLevel));
        return responses;
    }

    public void delete(String tierLevel) {
        String normalizedTier = normalizeTier(tierLevel);
        if (!store.remove(normalizedTier)) {
            throw new DiscountException("No discount config for tier: " + normalizedTier);
        }
    }

    public List<BenefitInput> resolveDiscountsForTier(String tierLevel) {
        if (tierLevel == null || tierLevel.isBlank()) {
            return List.of();
        }
        return store.findByTier(tierLevel).orElse(List.of());
    }

    private static String normalizeTier(String tierLevel) {
        if (tierLevel == null || tierLevel.isBlank()) {
            throw new DiscountException("tierLevel is required");
        }
        return tierLevel.trim().toUpperCase();
    }
}
