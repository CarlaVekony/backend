package com.example.vacationPlanner.controller;

import com.example.vacationPlanner.model.Activity;
import com.example.vacationPlanner.service.ActivityService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin
public class ActivityController {

    private final ActivityService service;

    public ActivityController(ActivityService service) {
        this.service = service;
    }

    @GetMapping("/{itineraryId}")
    public List<Activity> getActivities(@PathVariable Long itineraryId) {
        return service.getByItinerary(itineraryId);
    }

    @PostMapping
    public Activity createActivity(@RequestBody Activity act) {
        return service.create(act);
    }

    @PutMapping("/{id}")
    public Activity updateActivity(@PathVariable Long id, @RequestBody Activity act) {
        act.setId(id);
        return service.update(act);
    }

    @DeleteMapping("/{id}")
    public void deleteActivity(@PathVariable Long id) {
        service.delete(id);
    }
}
