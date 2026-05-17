package com.firstclub.catalog.controller;

import com.firstclub.catalog.domain.Style;
import com.firstclub.catalog.service.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/catalog")
    public List<Style> getCatalog() {
        return catalogService.getCatalog();
    }

    @GetMapping("/styles/{styleId}")
    public Style getStyle(@PathVariable String styleId) {
        return catalogService.getStyle(styleId);
    }
}
