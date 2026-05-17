package com.firstclub.discount.dto;

import java.util.Map;

public record BenefitInput(
        String type,
        String description,
        Map<String, String> config
) {}
