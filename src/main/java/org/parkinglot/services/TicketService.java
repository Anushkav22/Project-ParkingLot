package org.parkinglot.services;

import org.parkinglot.exceptions.GateNotFoundException;
import org.parkinglot.models.*;
import org.parkinglot.repositories.GateRepository;
import org.parkinglot.repositories.VehicleRepository;
import org.parkinglot.strategies.ParkingSpotAssignmentStrategy;

import java.util.Date;
import java.util.Optional;

public class TicketService {
    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private ParkingSpotAssignmentStrategy parkingSpotAssignmentStrategy;
    public TicketService(GateRepository gateRepository,
                         VehicleRepository vehicleRepository,
                         ParkingSpotAssignmentStrategy parkingSpotAssignmentStrategy) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingSpotAssignmentStrategy = parkingSpotAssignmentStrategy;
    }
    public Ticket issueTicket(String vehicleNumber,
                              String ownerName,
                              long gateID,
                              long operatorId) throws GateNotFoundException {

        Ticket ticket = new Ticket();
        ticket.setEntry_time(new Date());

        //get the gate obj
        Optional<Gate> optionalGate = gateRepository.findByGateId(gateID);
        if(optionalGate.isEmpty()){
            throw new GateNotFoundException("Invalid gate id passed");
        }
        Gate gate = optionalGate.get();
        ticket.setGate(gate);
        ticket.setOperator(gate.getOperator());
        Optional<Vehicle> optionalVehicle = vehicleRepository.findVehicleNumber(vehicleNumber);
        Vehicle vehicle = null;

        if(optionalVehicle.isEmpty()){
            vehicle  = new Vehicle();
            vehicle.setOwnerName(ownerName);
            vehicle.setNumber(vehicleNumber);
             vehicle  =vehicleRepository.save(vehicle);

        } else{
            vehicle = optionalVehicle.get();
        }
        ticket.setVehicle(vehicle);
        ParkingLot parkingLot = gate.getParkingLot();
        ticket.setParkingSpot(parkingSpotAssignmentStrategy.assignParkingSpot(vehicle, parkingLot));

        return ticket;
    }
}


/*
Service classes should be as general as possible
 */