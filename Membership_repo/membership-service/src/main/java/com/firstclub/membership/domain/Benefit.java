package com.firstclub.membership.domain;

import java.util.Map;

public record Benefit(
        BenefitType type,
        String description,
        Map<String, String> config
) {
    public static Benefit of(BenefitType type, String description) {
        return new Benefit(type, description, Map.of());
    }

    public static Benefit withConfig(BenefitType type, String description, Map<String, String> config) {
        return new Benefit(type, description, Map.copyOf(config));
    }
}
