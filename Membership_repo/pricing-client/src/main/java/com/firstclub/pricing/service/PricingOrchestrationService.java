package com.firstclub.pricing.service;

import com.firstclub.pricing.client.CatalogClient;
import com.firstclub.pricing.client.DiscountClient;
import com.firstclub.pricing.client.MembershipClient;
import com.firstclub.pricing.client.dto.ApplyDiscountRequestDto;
import com.firstclub.pricing.client.dto.PricingContextDto;
import com.firstclub.pricing.client.dto.StyleDto;
import com.firstclub.pricing.dto.StylePriceResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class PricingOrchestrationService {

    private final CatalogClient catalogClient;
    private final MembershipClient membershipClient;
    private final DiscountClient discountClient;

    public PricingOrchestrationService(
            CatalogClient catalogClient,
            MembershipClient membershipClient,
            DiscountClient discountClient) {
        this.catalogClient = catalogClient;
        this.membershipClient = membershipClient;
        this.discountClient = discountClient;
    }

    public StylePriceResponse getPriceForMember(String styleId, String userId) {
        CompletableFuture<StyleDto> styleFuture =
                CompletableFuture.supplyAsync(() -> catalogClient.getStyle(styleId));
        CompletableFuture<PricingContextDto> membershipFuture =
                CompletableFuture.supplyAsync(() -> membershipClient.getPricingContext(userId));

        StyleDto style = styleFuture.join();
        PricingContextDto membership = membershipFuture.join();

        ApplyDiscountRequestDto discountRequest = new ApplyDiscountRequestDto(
                userId,
                style.id(),
                style.name(),
                style.category(),
                style.basePrice(),
                style.currency(),
                membership.hasActiveMembership(),
                membership.tierLevel(),
                membership.tierDisplayName(),
                membership.benefits() != null ? membership.benefits() : List.of()
        );

        var pricing = discountClient.applyDiscount(discountRequest);
        return new StylePriceResponse(style, membership, pricing);
    }
}
