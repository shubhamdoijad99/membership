package com.firstclub.pricing.client;

import com.firstclub.pricing.client.dto.ApplyDiscountRequestDto;
import com.firstclub.pricing.client.dto.ApplyDiscountResponseDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class DiscountClient {

    private final RestClient restClient;

    public DiscountClient(RestClient discountRestClient) {
        this.restClient = discountRestClient;
    }

    public ApplyDiscountResponseDto applyDiscount(ApplyDiscountRequestDto request) {
        return restClient.post()
                .uri("/api/v1/discounts/apply")
                .body(request)
                .retrieve()
                .body(ApplyDiscountResponseDto.class);
    }
}
