package com.firstclub.catalog.service;

import com.firstclub.catalog.domain.Style;
import com.firstclub.catalog.exception.CatalogException;
import com.firstclub.catalog.repository.StyleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {

    private final StyleRepository styleRepository;

    public CatalogService(StyleRepository styleRepository) {
        this.styleRepository = styleRepository;
    }

    public List<Style> getCatalog() {
        return styleRepository.findAllActive();
    }

    public Style getStyle(String styleId) {
        return styleRepository.findById(styleId)
                .filter(Style::active)
                .orElseThrow(() -> new CatalogException("Style not found: " + styleId));
    }
}
