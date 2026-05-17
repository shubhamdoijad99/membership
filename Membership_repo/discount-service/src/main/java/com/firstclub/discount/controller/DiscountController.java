package com.firstclub.discount.controller;

import com.firstclub.discount.dto.ApplyDiscountRequest;
import com.firstclub.discount.dto.ApplyDiscountResponse;
import com.firstclub.discount.service.DiscountEngine;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/discounts")
public class DiscountController {

    private final DiscountEngine discountEngine;

    public DiscountController(DiscountEngine discountEngine) {
        this.discountEngine = discountEngine;
    }

    @PostMapping("/apply")
    public ApplyDiscountResponse apply(@Valid @RequestBody ApplyDiscountRequest request) {
        return discountEngine.apply(request);
    }
}
