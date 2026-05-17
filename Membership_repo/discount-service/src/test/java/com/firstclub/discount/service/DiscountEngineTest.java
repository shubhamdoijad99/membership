package com.firstclub.discount.service;

import com.firstclub.discount.dto.ApplyDiscountRequest;
import com.firstclub.discount.dto.BenefitInput;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DiscountEngineTest {

    private final DiscountEngine engine = new DiscountEngine();

    @Test
    void appliesCategorySpecificDiscount() {
        var request = new ApplyDiscountRequest(
                "u1", "style-001", "Rice", "groceries", new BigDecimal("1000"), "INR",
                true, "SILVER", "Silver",
                List.of(new BenefitInput("EXTRA_DISCOUNT_PERCENT", "5% groceries",
                        Map.of("percent", "5", "categories", "groceries")))
        );

        var response = engine.apply(request);
        assertEquals(new BigDecimal("50.00"), response.totalDiscount());
        assertEquals(new BigDecimal("950.00"), response.finalPrice());
    }

    @Test
    void noDiscountWithoutMembership() {
        var request = new ApplyDiscountRequest(
                "u1", "style-001", "Rice", "groceries", new BigDecimal("1000"), "INR",
                false, null, null, List.of()
        );

        var response = engine.apply(request);
        assertEquals(0, response.totalDiscount().compareTo(BigDecimal.ZERO));
        assertTrue(response.appliedDiscounts().isEmpty());
    }
}
