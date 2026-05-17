package com.firstclub.catalog.repository;

import com.firstclub.catalog.domain.Style;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class InMemoryStyleRepository implements StyleRepository {

    private final Map<String, Style> styles = new ConcurrentHashMap<>();

    public void save(Style style) {
        styles.put(style.id(), style);
    }

    @Override
    public List<Style> findAllActive() {
        return styles.values().stream()
                .filter(Style::active)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Style> findById(String id) {
        return Optional.ofNullable(styles.get(id));
    }
}
