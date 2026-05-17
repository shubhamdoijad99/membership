package com.firstclub.membership.config;

import com.firstclub.membership.criteria.CohortCriterion;
import com.firstclub.membership.criteria.MonthlyOrderValueCriterion;
import com.firstclub.membership.criteria.OrderCountCriterion;
import com.firstclub.membership.criteria.TierCriterion;
import com.firstclub.membership.domain.TierLevel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class MembershipConfig {

    @Bean
    public List<TierCriterion> tierCriteria() {
        return List.of(
                new OrderCountCriterion(TierLevel.SILVER, 1),
                new OrderCountCriterion(TierLevel.GOLD, 10),
                new OrderCountCriterion(TierLevel.PLATINUM, 25),
                new MonthlyOrderValueCriterion(TierLevel.GOLD, new BigDecimal("5000")),
                new MonthlyOrderValueCriterion(TierLevel.PLATINUM, new BigDecimal("15000")),
                new CohortCriterion(TierLevel.PLATINUM, "VIP_EARLY_ADOPTERS")
        );
    }
}
