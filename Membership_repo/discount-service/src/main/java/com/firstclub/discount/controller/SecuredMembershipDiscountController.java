package com.firstclub.discount.controller;

import com.firstclub.discount.dto.ConfigureMembershipDiscountRequest;
import com.firstclub.discount.dto.MembershipDiscountConfigResponse;
import com.firstclub.discount.service.MembershipDiscountConfigService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/secured/membership-discounts")
public class SecuredMembershipDiscountController {

    private final MembershipDiscountConfigService configService;

    public SecuredMembershipDiscountController(MembershipDiscountConfigService configService) {
        this.configService = configService;
    }

    @PutMapping("/{tierLevel}")
    public MembershipDiscountConfigResponse configure(
            @PathVariable String tierLevel,
            @Valid @RequestBody ConfigureMembershipDiscountRequest request) {
        return configService.configure(tierLevel, request);
    }

    @GetMapping("/{tierLevel}")
    public MembershipDiscountConfigResponse get(@PathVariable String tierLevel) {
        return configService.get(tierLevel);
    }

    @GetMapping
    public List<MembershipDiscountConfigResponse> listAll() {
        return configService.listAll();
    }

    @DeleteMapping("/{tierLevel}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String tierLevel) {
        configService.delete(tierLevel);
    }
}
