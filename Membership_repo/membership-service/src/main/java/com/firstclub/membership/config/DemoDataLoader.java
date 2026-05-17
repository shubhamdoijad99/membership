package com.firstclub.membership.config;

import com.firstclub.membership.domain.Benefit;
import com.firstclub.membership.domain.BenefitType;
import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.PlanDuration;
import com.firstclub.membership.domain.TierLevel;
import com.firstclub.membership.repository.InMemoryMembershipCatalogRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Configuration
public class DemoDataLoader {

    @Bean
    CommandLineRunner seedCatalog(InMemoryMembershipCatalogRepository catalog) {
        return args -> {
            catalog.savePlan(new MembershipPlan(
                    "plan-monthly", "Monthly Pass", PlanDuration.MONTHLY,
                    new BigDecimal("199"), "INR", true));
            catalog.savePlan(new MembershipPlan(
                    "plan-quarterly", "Quarterly Pass", PlanDuration.QUARTERLY,
                    new BigDecimal("499"), "INR", true));
            catalog.savePlan(new MembershipPlan(
                    "plan-yearly", "Yearly Pass", PlanDuration.YEARLY,
                    new BigDecimal("1499"), "INR", true));

            catalog.saveTier(new MembershipTier(
                    "tier-silver", TierLevel.SILVER, "Silver",
                    List.of(
                            Benefit.of(BenefitType.FREE_DELIVERY, "Free delivery on orders above ₹499"),
                            Benefit.withConfig(BenefitType.EXTRA_DISCOUNT_PERCENT, "5% extra on groceries",
                                    Map.of("percent", "5", "categories", "groceries"))
                    ), true));

            catalog.saveTier(new MembershipTier(
                    "tier-gold", TierLevel.GOLD, "Gold",
                    List.of(
                            Benefit.of(BenefitType.FREE_DELIVERY, "Free delivery on all eligible orders"),
                            Benefit.withConfig(BenefitType.EXTRA_DISCOUNT_PERCENT, "10% extra on selected categories",
                                    Map.of("percent", "10")),
                            Benefit.of(BenefitType.EARLY_SALE_ACCESS, "24h early access to sales"),
                            Benefit.of(BenefitType.EXCLUSIVE_COUPONS, "Monthly exclusive coupons")
                    ), true));

            catalog.saveTier(new MembershipTier(
                    "tier-platinum", TierLevel.PLATINUM, "Platinum",
                    List.of(
                            Benefit.of(BenefitType.FREE_DELIVERY, "Unlimited free delivery"),
                            Benefit.withConfig(BenefitType.EXTRA_DISCOUNT_PERCENT, "15% extra on selected items",
                                    Map.of("percent", "15")),
                            Benefit.of(BenefitType.EXCLUSIVE_DEALS, "Members-only deals"),
                            Benefit.of(BenefitType.EARLY_SALE_ACCESS, "48h early access to sales"),
                            Benefit.of(BenefitType.PRIORITY_SUPPORT, "Priority customer support"),
                            Benefit.of(BenefitType.FASTER_DELIVERY, "Priority delivery slots")
                    ), true));
        };
    }
}
