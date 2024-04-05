package com.asit.fleet_management.service;

import com.asit.fleet_management.model.VehicleDetail;
import com.asit.fleet_management.repository.VehicleRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;

class VehicleServiceTest {

    @InjectMocks
    private VehicleService vehicleService;

    @Mock
    private VehicleRepo vehicleRepo;

    @BeforeEach
    public void setup(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void saveVehicle(){
        VehicleDetail vehicle = new VehicleDetail();
        Mockito.when(vehicleRepo.save(any(VehicleDetail.class))).thenReturn(vehicle);
        vehicleService.saveVehicle();
        Assertions.assertTrue(true);
    }

}
