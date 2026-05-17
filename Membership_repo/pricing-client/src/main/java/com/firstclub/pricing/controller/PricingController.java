package com.firstclub.pricing.controller;

import com.firstclub.pricing.dto.StylePriceResponse;
import com.firstclub.pricing.service.PricingOrchestrationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pricing")
public class PricingController {

    private final PricingOrchestrationService orchestrationService;

    public PricingController(PricingOrchestrationService orchestrationService) {
        this.orchestrationService = orchestrationService;
    }

    @GetMapping("/styles/{styleId}/users/{userId}")
    public StylePriceResponse getPriceForMember(
            @PathVariable String styleId,
            @PathVariable String userId) {
        return orchestrationService.getPriceForMember(styleId, userId);
    }
}
