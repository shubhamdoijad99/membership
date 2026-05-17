package com.firstclub.membership.service;

import com.firstclub.membership.domain.UserActivitySnapshot;
import com.firstclub.membership.dto.UpdateActivityRequest;
import com.firstclub.membership.repository.UserActivityRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserActivityService {

    private final UserActivityRepository activityRepository;

    public UserActivityService(UserActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    public UserActivitySnapshot updateActivity(UpdateActivityRequest request) {
        Set<String> cohorts = request.cohorts() != null ? new HashSet<>(request.cohorts()) : Set.of();
        UserActivitySnapshot snapshot = new UserActivitySnapshot(
                request.userId(),
                request.totalOrderCount(),
                request.monthlyOrderValue(),
                Set.copyOf(cohorts)
        );
        activityRepository.save(snapshot);
        return snapshot;
    }

    public UserActivitySnapshot getActivity(String userId) {
        return activityRepository.findByUserId(userId)
                .orElse(new UserActivitySnapshot(userId, 0, java.math.BigDecimal.ZERO, Set.of()));
    }
}
