package com.firstclub.membership.criteria;

import com.firstclub.membership.domain.TierLevel;
import com.firstclub.membership.domain.UserActivitySnapshot;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TierEvaluationEngineTest {

    private final TierEvaluationEngine engine = new TierEvaluationEngine(List.of(
            new OrderCountCriterion(TierLevel.SILVER, 1),
            new OrderCountCriterion(TierLevel.GOLD, 10),
            new OrderCountCriterion(TierLevel.PLATINUM, 25),
            new MonthlyOrderValueCriterion(TierLevel.GOLD, new BigDecimal("5000")),
            new CohortCriterion(TierLevel.PLATINUM, "VIP_EARLY_ADOPTERS")
    ));

    @Test
    void defaultsToSilverWithNoActivity() {
        var activity = new UserActivitySnapshot("u1", 0, BigDecimal.ZERO, Set.of());
        assertEquals(TierLevel.SILVER, engine.evaluateEligibleTier(activity));
    }

    @Test
    void qualifiesGoldByOrderCount() {
        var activity = new UserActivitySnapshot("u1", 12, BigDecimal.ZERO, Set.of());
        assertEquals(TierLevel.GOLD, engine.evaluateEligibleTier(activity));
    }

    @Test
    void qualifiesPlatinumByCohort() {
        var activity = new UserActivitySnapshot("u1", 0, BigDecimal.ZERO, Set.of("VIP_EARLY_ADOPTERS"));
        assertEquals(TierLevel.PLATINUM, engine.evaluateEligibleTier(activity));
    }
}
