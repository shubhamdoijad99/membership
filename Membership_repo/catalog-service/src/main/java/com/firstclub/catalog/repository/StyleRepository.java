package com.firstclub.catalog.repository;

import com.firstclub.catalog.domain.Style;

import java.util.List;
import java.util.Optional;

public interface StyleRepository {

    List<Style> findAllActive();

    Optional<Style> findById(String id);
}
