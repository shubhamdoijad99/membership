package com.firstclub.pricing.client;

import com.firstclub.pricing.client.dto.PricingContextDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MembershipClient {

    private final RestClient restClient;

    public MembershipClient(RestClient membershipRestClient) {
        this.restClient = membershipRestClient;
    }

    public PricingContextDto getPricingContext(String userId) {
        return restClient.get()
                .uri("/api/v1/memberships/users/{userId}/pricing-context", userId)
                .retrieve()
                .body(PricingContextDto.class);
    }
}
