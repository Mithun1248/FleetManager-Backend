package com.asit.fleet_management.controller;

import com.asit.fleet_management.model.Trip;
import com.asit.fleet_management.repository.TripRepo;
import com.asit.fleet_management.repository.TripViewRepo;
import com.asit.fleet_management.view.TripView;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trip")
@RequiredArgsConstructor
public class TripController {

    private final TripRepo tripRepo;

    private final TripViewRepo tripViewRepo;

    @PostMapping("/add")
    public String addTrip(@RequestBody Trip trip){
        tripRepo.save(trip);
        return "Trip added!";
    }

    @GetMapping("/get")
    public List<TripView> getTripDetails(){
        return tripViewRepo.findAll();
    }
}
