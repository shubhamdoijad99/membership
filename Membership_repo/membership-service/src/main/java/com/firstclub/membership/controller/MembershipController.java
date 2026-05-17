package com.firstclub.membership.controller;

import com.firstclub.membership.dto.CatalogResponse;
import com.firstclub.membership.dto.MembershipStatusResponse;
import com.firstclub.membership.dto.PricingContextResponse;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.TierChangeRequest;
import com.firstclub.membership.service.MembershipCatalogService;
import com.firstclub.membership.service.PricingContextService;
import com.firstclub.membership.service.SubscriptionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/memberships")
public class MembershipController {

    private final MembershipCatalogService catalogService;
    private final SubscriptionService subscriptionService;
    private final PricingContextService pricingContextService;

    public MembershipController(
            MembershipCatalogService catalogService,
            SubscriptionService subscriptionService,
            PricingContextService pricingContextService) {
        this.catalogService = catalogService;
        this.subscriptionService = subscriptionService;
        this.pricingContextService = pricingContextService;
    }

    @GetMapping("/catalog")
    public CatalogResponse getCatalog() {
        return catalogService.getCatalog();
    }

    @PostMapping("/subscribe")
    @ResponseStatus(HttpStatus.CREATED)
    public MembershipStatusResponse subscribe(@Valid @RequestBody SubscribeRequest request) {
        return subscriptionService.subscribe(request);
    }

    @GetMapping("/users/{userId}/status")
    public MembershipStatusResponse getStatus(@PathVariable String userId) {
        return subscriptionService.getStatus(userId);
    }

    @GetMapping("/users/{userId}/pricing-context")
    public PricingContextResponse getPricingContext(@PathVariable String userId) {
        return pricingContextService.getPricingContext(userId);
    }

    @PutMapping("/users/{userId}/upgrade")
    public MembershipStatusResponse upgrade(
            @PathVariable String userId,
            @Valid @RequestBody TierChangeRequest request) {
        return subscriptionService.upgradeTier(userId, request);
    }

    @PutMapping("/users/{userId}/downgrade")
    public MembershipStatusResponse downgrade(
            @PathVariable String userId,
            @Valid @RequestBody TierChangeRequest request) {
        return subscriptionService.downgradeTier(userId, request);
    }

    @PostMapping("/users/{userId}/cancel")
    public MembershipStatusResponse cancel(@PathVariable String userId) {
        return subscriptionService.cancel(userId);
    }

    @PostMapping("/users/{userId}/recalculate-tier")
    public MembershipStatusResponse recalculateTier(@PathVariable String userId) {
        return subscriptionService.recalculateTier(userId);
    }
}
