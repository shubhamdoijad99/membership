package com.firstclub.membership.repository;

import com.firstclub.membership.domain.UserActivitySnapshot;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserActivityRepository implements UserActivityRepository {

    private final Map<String, UserActivitySnapshot> store = new ConcurrentHashMap<>();

    @Override
    public Optional<UserActivitySnapshot> findByUserId(String userId) {
        return Optional.ofNullable(store.get(userId));
    }

    @Override
    public void save(UserActivitySnapshot snapshot) {
        store.put(snapshot.userId(), snapshot);
    }
}
