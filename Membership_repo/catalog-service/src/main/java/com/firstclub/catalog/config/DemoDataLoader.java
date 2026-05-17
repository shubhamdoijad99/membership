package com.firstclub.catalog.config;

import com.firstclub.catalog.domain.Style;
import com.firstclub.catalog.repository.InMemoryStyleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DemoDataLoader {

    @Bean
    CommandLineRunner seedStyles(InMemoryStyleRepository repository) {
        return args -> {
            repository.save(new Style(
                    "style-001", "Organic Basmati Rice 5kg",
                    "Premium aged basmati rice", "groceries",
                    new BigDecimal("899"), "INR", true));
            repository.save(new Style(
                    "style-002", "Wireless Noise-Cancelling Headphones",
                    "Over-ear ANC headphones", "electronics",
                    new BigDecimal("4999"), "INR", true));
            repository.save(new Style(
                    "style-003", "Cold-Pressed Olive Oil 1L",
                    "Extra virgin olive oil", "groceries",
                    new BigDecimal("1299"), "INR", true));
            repository.save(new Style(
                    "style-004", "Smart Fitness Band",
                    "Heart-rate and sleep tracking", "electronics",
                    new BigDecimal("2499"), "INR", true));
        };
    }
}
