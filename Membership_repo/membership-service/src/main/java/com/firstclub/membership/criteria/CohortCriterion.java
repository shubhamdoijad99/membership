package com.firstclub.membership.criteria;

import com.firstclub.membership.domain.TierLevel;
import com.firstclub.membership.domain.UserActivitySnapshot;

public record CohortCriterion(TierLevel targetTier, String cohortId) implements TierCriterion {

    @Override
    public boolean isSatisfied(UserActivitySnapshot activity) {
        return activity.cohorts().contains(cohortId);
    }

    @Override
    public String description() {
        return "User in cohort '" + cohortId + "' qualifies for " + targetTier;
    }
}
