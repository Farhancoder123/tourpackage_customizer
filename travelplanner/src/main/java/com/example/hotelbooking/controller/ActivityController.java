package com.example.hotelbooking.controller;

import com.example.hotelbooking.model.Activity;
import com.example.hotelbooking.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "*")
public class ActivityController {

    private final ActivityRepository activityRepository;

    @Autowired
    public ActivityController(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    @GetMapping
    public List<Activity> getActivities(@RequestParam Long destinationId) {
        return activityRepository.findByDestinationIdOrderByRatingDesc(destinationId);
    }

    @GetMapping("/{id}")
    public Activity getActivity(@PathVariable Long id) {
        return activityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Activity not found"));
    }
}
