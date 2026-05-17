package com.firstclub.discount.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "discount.admin")
public record DiscountAdminProperties(String apiKey) {}
