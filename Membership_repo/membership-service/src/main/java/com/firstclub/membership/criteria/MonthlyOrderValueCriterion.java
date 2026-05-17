package com.firstclub.membership.criteria;

import com.firstclub.membership.domain.TierLevel;
import com.firstclub.membership.domain.UserActivitySnapshot;

import java.math.BigDecimal;

public record MonthlyOrderValueCriterion(TierLevel targetTier, BigDecimal minimumValue) implements TierCriterion {

    @Override
    public boolean isSatisfied(UserActivitySnapshot activity) {
        return activity.monthlyOrderValue().compareTo(minimumValue) >= 0;
    }

    @Override
    public String description() {
        return "Monthly order value >= " + minimumValue + " for " + targetTier;
    }
}
