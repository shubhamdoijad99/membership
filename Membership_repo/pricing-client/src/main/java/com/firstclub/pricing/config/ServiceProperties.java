package com.firstclub.pricing.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "services")
public record ServiceProperties(
        ServiceEndpoint catalog,
        ServiceEndpoint membership,
        ServiceEndpoint discount
) {
    public record ServiceEndpoint(String baseUrl) {}
}
