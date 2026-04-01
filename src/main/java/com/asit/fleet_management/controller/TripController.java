package com.asit.fleet_management.controller;

import com.asit.fleet_management.model.Trip;
import com.asit.fleet_management.repository.TripRepo;
import com.asit.fleet_management.repository.TripViewRepo;
import com.asit.fleet_management.view.TripView;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trip")
@RequiredArgsConstructor
@Tag(name = "Trip Management", description = "Operations related to fleet vehicle journeys and tracking")
public class TripController {

    private final TripRepo tripRepo;
    private final TripViewRepo tripViewRepo;

    @Operation(
            summary = "Record a new trip",
            description = "Persists a new trip record to the system. Expects full trip details in the request body."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Trip successfully persisted"),
            @ApiResponse(responseCode = "400", description = "Invalid trip data provided")
    })
    @PostMapping("/add")
    public String addTrip(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Details of the trip to be added",
                    required = true
            )
            @RequestBody Trip trip){
        tripRepo.save(trip);
        return "Trip added!";
    }

    @Operation(
            summary = "Get all trip summaries",
            description = "Retrieves a list of trips using a read-optimized view. This includes joined data like Driver names and Vehicle details."
    )
    @GetMapping("/get")
    public List<TripView> getTripDetails(){
        return tripViewRepo.findAll();
    }
}