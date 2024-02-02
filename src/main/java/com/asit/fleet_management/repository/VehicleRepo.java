package com.asit.fleet_management.repository;

import com.asit.fleet_management.model.VehicleDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepo extends JpaRepository<VehicleDetail,String> {
}
