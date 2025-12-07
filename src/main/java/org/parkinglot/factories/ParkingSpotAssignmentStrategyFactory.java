package org.parkinglot.factories;

import org.parkinglot.models.ParkingSpotStrategyType;
import org.parkinglot.strategies.NearestSpotAssignmentStrategy;
import org.parkinglot.strategies.ParkingSpotAssignmentStrategy;

public class ParkingSpotAssignmentStrategyFactory {
    public static ParkingSpotAssignmentStrategy getParkingLotStrategy(ParkingSpotStrategyType parkingSpotStrategyType) {
        if (parkingSpotStrategyType.equals(ParkingSpotStrategyType.Nearest)){
            return new NearestSpotAssignmentStrategy();
        } else{
            return null;
        }
    }
}
