package org.parkinglot.strategies;

import org.parkinglot.models.ParkingFloor;
import org.parkinglot.models.ParkingLot;
import org.parkinglot.models.ParkingSpot;
import org.parkinglot.models.Vehicle;

public interface ParkingSpotAssignmentStrategy {
  public  ParkingSpot assignParkingSpot(Vehicle vehicle, ParkingLot parkingLot);

}
