package com.firstclub.membership.criteria;

import com.firstclub.membership.domain.TierLevel;
import com.firstclub.membership.domain.UserActivitySnapshot;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class TierEvaluationEngine {

    private final List<TierCriterion> criteria;

    public TierEvaluationEngine(List<TierCriterion> criteria) {
        this.criteria = List.copyOf(criteria);
    }

    public TierLevel evaluateEligibleTier(UserActivitySnapshot activity) {
        Map<TierLevel, Boolean> tierQualified = new EnumMap<>(TierLevel.class);

        for (TierLevel level : TierLevel.values()) {
            tierQualified.put(level, false);
        }

        for (TierCriterion criterion : criteria) {
            if (criterion.isSatisfied(activity)) {
                tierQualified.put(criterion.targetTier(), true);
            }
        }

        return tierQualified.entrySet().stream()
                .filter(Map.Entry::getValue)
                .map(Map.Entry::getKey)
                .max(Comparator.comparingInt(TierLevel::getRank))
                .orElse(TierLevel.SILVER);
    }

    public List<TierCriterion> getCriteria() {
        return criteria;
    }
}
