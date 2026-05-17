package com.firstclub.discount.dto;

import java.util.List;

public record MembershipDiscountConfigResponse(
        String tierLevel,
        List<BenefitInput> discounts
) {}
