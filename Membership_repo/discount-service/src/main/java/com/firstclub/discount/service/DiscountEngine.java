package com.firstclub.discount.service;

import com.firstclub.discount.dto.AppliedDiscountLine;
import com.firstclub.discount.dto.ApplyDiscountRequest;
import com.firstclub.discount.dto.ApplyDiscountResponse;
import com.firstclub.discount.dto.BenefitInput;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DiscountEngine {

    private static final String EXTRA_DISCOUNT = "EXTRA_DISCOUNT_PERCENT";

    public ApplyDiscountResponse apply(ApplyDiscountRequest request) {
        List<AppliedDiscountLine> lines = new ArrayList<>();
        BigDecimal running = request.basePrice();

        if (request.hasActiveMembership() && request.benefits() != null) {
            for (BenefitInput benefit : request.benefits()) {
                if (EXTRA_DISCOUNT.equals(benefit.type())) {
                    Optional<AppliedResult> applied = applyPercentDiscount(request, benefit, running);
                    if (applied.isPresent()) {
                        AppliedResult result = applied.get();
                        lines.add(result.line());
                        running = result.priceAfter();
                    }
                }
            }
        }

        BigDecimal totalDiscount = request.basePrice().subtract(running).max(BigDecimal.ZERO);
        return new ApplyDiscountResponse(
                request.userId(),
                request.styleId(),
                request.styleName(),
                request.category(),
                request.currency(),
                request.basePrice(),
                totalDiscount.setScale(2, RoundingMode.HALF_UP),
                running.setScale(2, RoundingMode.HALF_UP),
                request.hasActiveMembership(),
                request.tierLevel(),
                lines
        );
    }

    private Optional<AppliedResult> applyPercentDiscount(
            ApplyDiscountRequest request, BenefitInput benefit, BigDecimal currentPrice) {
        if (benefit.config() == null || !benefit.config().containsKey("percent")) {
            return Optional.empty();
        }

        String categories = benefit.config().getOrDefault("categories", "");
        if (!categories.isBlank() && !categories.equalsIgnoreCase(request.category())) {
            return Optional.empty();
        }

        BigDecimal percent = new BigDecimal(benefit.config().get("percent"));
        BigDecimal discountAmount = currentPrice
                .multiply(percent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal after = currentPrice.subtract(discountAmount).max(BigDecimal.ZERO);

        AppliedDiscountLine line = new AppliedDiscountLine(
                EXTRA_DISCOUNT,
                benefit.description() != null ? benefit.description() : percent + "% member discount",
                discountAmount
        );
        return Optional.of(new AppliedResult(line, after));
    }

    private record AppliedResult(AppliedDiscountLine line, BigDecimal priceAfter) {}
}
