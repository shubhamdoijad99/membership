package com.firstclub.membership.criteria;

import com.firstclub.membership.domain.TierLevel;
import com.firstclub.membership.domain.UserActivitySnapshot;

public record OrderCountCriterion(TierLevel targetTier, int minimumOrders) implements TierCriterion {

    @Override
    public boolean isSatisfied(UserActivitySnapshot activity) {
        return activity.totalOrderCount() >= minimumOrders;
    }

    @Override
    public String description() {
        return "At least " + minimumOrders + " orders for " + targetTier;
    }
}
