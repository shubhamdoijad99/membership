package com.firstclub.discount.config;

import com.firstclub.discount.dto.BenefitInput;
import com.firstclub.discount.dto.ConfigureMembershipDiscountRequest;
import com.firstclub.discount.service.MembershipDiscountConfigService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class DemoDiscountConfigLoader {

    @Bean
    CommandLineRunner seedMembershipDiscounts(MembershipDiscountConfigService configService) {
        return args -> {
            configService.configure("SILVER", new ConfigureMembershipDiscountRequest(List.of(
                    new BenefitInput(
                            "EXTRA_DISCOUNT_PERCENT",
                            "5% extra on groceries",
                            Map.of("percent", "5", "categories", "groceries"))
            )));

            configService.configure("GOLD", new ConfigureMembershipDiscountRequest(List.of(
                    new BenefitInput(
                            "EXTRA_DISCOUNT_PERCENT",
                            "10% extra on all categories",
                            Map.of("percent", "10"))
            )));

            configService.configure("PLATINUM", new ConfigureMembershipDiscountRequest(List.of(
                    new BenefitInput(
                            "EXTRA_DISCOUNT_PERCENT",
                            "15% extra on groceries",
                            Map.of("percent", "15", "categories", "groceries")),
                    new BenefitInput(
                            "EXTRA_DISCOUNT_PERCENT",
                            "5% extra on electronics",
                            Map.of("percent", "5", "categories", "electronics"))
            )));
        };
    }
}
