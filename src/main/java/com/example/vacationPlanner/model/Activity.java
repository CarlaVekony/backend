package com.example.vacationPlanner.model;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double latitude;
    private double longitude;
    private LocalTime startTime;
    private int durationMinutes;
    private Double cost;

    @Column(length = 1000)
    private String notes;

    private String dayIdentifier; // e.g., "2025-07-12" as string for grouping

    @ManyToOne
    @JoinColumn(name = "itinerary_id")
    private Itinerary itinerary;
}
