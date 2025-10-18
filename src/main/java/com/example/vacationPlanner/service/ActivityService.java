package com.example.vacationPlanner.service;

import com.example.vacationPlanner.model.Activity;
import com.example.vacationPlanner.repository.ActivityRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ActivityService {

    private final ActivityRepository repo;

    public ActivityService(ActivityRepository repo) {
        this.repo = repo;
    }

    public List<Activity> getByItinerary(Long itineraryId) {
        return repo.findByItineraryId(itineraryId);
    }

    public Activity create(Activity activity) {
        return repo.save(activity);
    }

    public Activity update(Activity activity) {
        return repo.save(activity);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
