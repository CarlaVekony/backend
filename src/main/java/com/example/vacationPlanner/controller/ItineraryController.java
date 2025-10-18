package com.example.vacationPlanner.controller;

import com.example.vacationPlanner.model.Itinerary;
import com.example.vacationPlanner.service.ItineraryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/itineraries")
@CrossOrigin
public class ItineraryController {

    private final ItineraryService service;

    public ItineraryController(ItineraryService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public List<Itinerary> getUserItineraries(@PathVariable String userId) {
        return service.getByUser(userId);
    }

    @PostMapping
    public Itinerary createItinerary(@RequestBody Itinerary it) {
        return service.create(it);
    }

    @PutMapping("/{id}")
    public Itinerary updateItinerary(@PathVariable Long id, @RequestBody Itinerary it) {
        it.setId(id);
        return service.update(it);
    }

    @DeleteMapping("/{id}")
    public void deleteItinerary(@PathVariable Long id) {
        service.delete(id);
    }
}
