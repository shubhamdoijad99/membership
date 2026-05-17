package com.firstclub.discount.service;

import com.firstclub.discount.dto.BenefitInput;
import com.firstclub.discount.dto.ConfigureMembershipDiscountRequest;
import com.firstclub.discount.exception.DiscountException;
import com.firstclub.discount.store.MembershipDiscountConfigStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MembershipDiscountConfigServiceTest {

    private MembershipDiscountConfigService service;

    @BeforeEach
    void setUp() {
        service = new MembershipDiscountConfigService(new MembershipDiscountConfigStore());
    }

    @Test
    void configuresAndRetrievesByTier() {
        var request = new ConfigureMembershipDiscountRequest(List.of(
                new BenefitInput("EXTRA_DISCOUNT_PERCENT", "8% groceries",
                        Map.of("percent", "8", "categories", "groceries"))
        ));

        service.configure("gold", request);

        var stored = service.get("GOLD");
        assertEquals("GOLD", stored.tierLevel());
        assertEquals(1, stored.discounts().size());
        assertEquals("8", stored.discounts().get(0).config().get("percent"));
    }

    @Test
    void deleteRemovesConfig() {
        service.configure("SILVER", new ConfigureMembershipDiscountRequest(List.of(
                new BenefitInput("EXTRA_DISCOUNT_PERCENT", "5%", Map.of("percent", "5"))
        )));

        service.delete("silver");

        assertThrows(DiscountException.class, () -> service.get("SILVER"));
    }
}
