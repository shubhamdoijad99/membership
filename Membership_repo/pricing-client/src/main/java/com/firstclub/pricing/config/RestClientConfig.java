package com.firstclub.pricing.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    RestClient catalogRestClient(ServiceProperties properties) {
        return RestClient.builder()
                .baseUrl(properties.catalog().baseUrl())
                .build();
    }

    @Bean
    RestClient membershipRestClient(ServiceProperties properties) {
        return RestClient.builder()
                .baseUrl(properties.membership().baseUrl())
                .build();
    }

    @Bean
    RestClient discountRestClient(ServiceProperties properties) {
        return RestClient.builder()
                .baseUrl(properties.discount().baseUrl())
                .build();
    }
}
