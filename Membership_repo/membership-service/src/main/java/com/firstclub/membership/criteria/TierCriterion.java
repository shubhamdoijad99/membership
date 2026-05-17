package com.firstclub.membership.criteria;

import com.firstclub.membership.domain.TierLevel;
import com.firstclub.membership.domain.UserActivitySnapshot;

public interface TierCriterion {

    TierLevel targetTier();

    boolean isSatisfied(UserActivitySnapshot activity);

    String description();
}
