package com.example.vacationPlanner.service;

import com.example.vacationPlanner.model.Itinerary;
import com.example.vacationPlanner.repository.ItineraryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItineraryService {

    private final ItineraryRepository repo;

    public ItineraryService(ItineraryRepository repo) {
        this.repo = repo;
    }

    public List<Itinerary> getByUser(String userId) {
        return repo.findByUserId(userId);
    }

    public Itinerary create(Itinerary it) {
        return repo.save(it);
    }

    public Itinerary update(Itinerary it) {
        return repo.save(it);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
