package com.firstclub.membership.controller;

import com.firstclub.membership.domain.UserActivitySnapshot;
import com.firstclub.membership.dto.UpdateActivityRequest;
import com.firstclub.membership.service.UserActivityService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserActivityController {

    private final UserActivityService activityService;

    public UserActivityController(UserActivityService activityService) {
        this.activityService = activityService;
    }

    @PutMapping("/{userId}/activity")
    public UserActivitySnapshot updateActivity(
            @PathVariable String userId,
            @Valid @RequestBody UpdateActivityRequest request) {
        if (!userId.equals(request.userId())) {
            throw new com.firstclub.membership.exception.MembershipException("Path userId must match request body");
        }
        return activityService.updateActivity(request);
    }

    @GetMapping("/{userId}/activity")
    public UserActivitySnapshot getActivity(@PathVariable String userId) {
        return activityService.getActivity(userId);
    }
}
