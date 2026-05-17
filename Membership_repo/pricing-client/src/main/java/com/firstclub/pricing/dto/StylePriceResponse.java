package com.firstclub.pricing.dto;

import com.firstclub.pricing.client.dto.ApplyDiscountResponseDto;
import com.firstclub.pricing.client.dto.PricingContextDto;
import com.firstclub.pricing.client.dto.StyleDto;

public record StylePriceResponse(
        StyleDto style,
        PricingContextDto membership,
        ApplyDiscountResponseDto pricing
) {}
