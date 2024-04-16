package com.asit.fleet_management.repository;

import com.asit.fleet_management.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TripRepo extends JpaRepository<Trip,Integer> {
}
