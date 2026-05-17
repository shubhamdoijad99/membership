package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipPlan;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.dto.CatalogResponse;
import com.firstclub.membership.repository.MembershipCatalogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembershipCatalogService {

    private final MembershipCatalogRepository catalogRepository;

    public MembershipCatalogService(MembershipCatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }

    public CatalogResponse getCatalog() {
        List<MembershipPlan> plans = catalogRepository.findAllActivePlans();
        List<MembershipTier> tiers = catalogRepository.findAllActiveTiers();
        return new CatalogResponse(plans, tiers);
    }
}
