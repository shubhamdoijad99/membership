package com.firstclub.membership.dto;

import com.firstclub.membership.domain.TierLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubscribeRequest(
        @NotBlank String userId,
        @NotBlank String planId,
        @NotNull TierLevel tierLevel
) {}
