package com.asit.fleet_management.service;

import com.asit.fleet_management.model.VehicleDetail;
import com.asit.fleet_management.repository.VehicleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleService {
	private final VehicleRepo vehicleRepository;

//	@EventListener(ApplicationReadyEvent.class)
	public void saveVehicle(){
		VehicleDetail as34 = VehicleDetail.builder()
				.regNumber("AS34")
				.maintenanceCycleInKm(3000)
				.wheelSize(45)
				.build();
		vehicleRepository.save(as34);
	}
}
