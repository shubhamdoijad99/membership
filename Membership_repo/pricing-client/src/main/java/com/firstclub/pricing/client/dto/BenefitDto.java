package com.firstclub.pricing.client.dto;

import java.util.Map;

public record BenefitDto(
        String type,
        String description,
        Map<String, String> config
) {}
