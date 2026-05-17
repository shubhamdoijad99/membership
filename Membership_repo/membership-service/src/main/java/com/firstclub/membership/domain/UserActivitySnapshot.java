package com.firstclub.membership.domain;

import java.math.BigDecimal;
import java.util.Set;

public record UserActivitySnapshot(
        String userId,
        int totalOrderCount,
        BigDecimal monthlyOrderValue,
        Set<String> cohorts
) {}
