package com.firstclub.membership.repository;

import com.firstclub.membership.domain.UserActivitySnapshot;

import java.util.Optional;

public interface UserActivityRepository {

    Optional<UserActivitySnapshot> findByUserId(String userId);

    void save(UserActivitySnapshot snapshot);
}
