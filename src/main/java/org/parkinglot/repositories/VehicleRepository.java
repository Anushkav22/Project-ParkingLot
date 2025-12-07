package org.parkinglot.repositories;

import org.parkinglot.models.Vehicle;

import java.util.Optional;

public class VehicleRepository {
    //Output Vehicle obj will have id present
    public Vehicle save(Vehicle vehicle){
        return null;
    }
    public Optional<Vehicle> findVehicleId(Long id){
        return Optional.empty();
    }

    public Optional<Vehicle> findVehicleNumber(String vehicleNumber){
        return Optional.empty();
    }
}
