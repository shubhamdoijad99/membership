package com.firstclub.discount.store;

import com.firstclub.discount.dto.BenefitInput;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class MembershipDiscountConfigStore {

    private final Map<String, List<BenefitInput>> discountsByTier = new HashMap<>();

    public synchronized void put(String tierLevel, List<BenefitInput> discounts) {
        discountsByTier.put(normalize(tierLevel), List.copyOf(discounts));
    }

    public synchronized Optional<List<BenefitInput>> findByTier(String tierLevel) {
        return Optional.ofNullable(discountsByTier.get(normalize(tierLevel)))
                .map(List::copyOf);
    }

    public synchronized Map<String, List<BenefitInput>> findAll() {
        Map<String, List<BenefitInput>> snapshot = new HashMap<>();
        discountsByTier.forEach((tier, discounts) -> snapshot.put(tier, List.copyOf(discounts)));
        return snapshot;
    }

    public synchronized boolean remove(String tierLevel) {
        return discountsByTier.remove(normalize(tierLevel)) != null;
    }

    private static String normalize(String tierLevel) {
        return tierLevel.trim().toUpperCase();
    }
}
