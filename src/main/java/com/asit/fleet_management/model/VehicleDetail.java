package com.asit.fleet_management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDetail {
	@Id
	String regNumber;
	//No.of wheels ex.2 wheeler, 3 wheeler, 4 wheeler, 10 wheeler
	int numberOfWheel;
	//size of wheel in inches
	double wheelSize;
	//Ex LMB, HMB, Scooter
	VehicleClass vehicleClass;
	//Service duration in days
	int maintenanceCycleInDay;
	int maintenanceCycleInKm;
	double mileage;
	String variant;
	FuelType fuelType;
	int distanceTravelled;
	int rangeRemaining;
	LocalDate insuranceEndDate;
	
}
