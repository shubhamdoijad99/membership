package com.firstclub.pricing.client;

import com.firstclub.pricing.client.dto.StyleDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CatalogClient {

    private final RestClient restClient;

    public CatalogClient(RestClient catalogRestClient) {
        this.restClient = catalogRestClient;
    }

    public StyleDto getStyle(String styleId) {
        return restClient.get()
                .uri("/api/v1/styles/{styleId}", styleId)
                .retrieve()
                .body(StyleDto.class);
    }
}
