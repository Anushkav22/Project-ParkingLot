package org.parkinglot.strategies;

import org.parkinglot.models.ParkingLot;
import org.parkinglot.models.ParkingSpot;
import org.parkinglot.models.Vehicle;

public class NearestSpotAssignmentStrategy implements ParkingSpotAssignmentStrategy {
    @Override
    public ParkingSpot assignParkingSpot(Vehicle vehicle, ParkingLot parkingLot) {
        return new ParkingSpot();
    }
}
