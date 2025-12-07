package org.parkinglot;

import org.parkinglot.DTO.IssueTicketRequestDto;
import org.parkinglot.DTO.IssueTicketResponseDto;
import org.parkinglot.controllers.TicketController;
import org.parkinglot.factories.ParkingSpotAssignmentStrategyFactory;
import org.parkinglot.models.ParkingSpotStrategyType;
import org.parkinglot.models.Ticket;
import org.parkinglot.repositories.GateRepository;
import org.parkinglot.repositories.VehicleRepository;
import org.parkinglot.services.TicketService;
import org.parkinglot.strategies.ParkingSpotAssignmentStrategy;

public class ParkingLotApplication {
    public static void main(String[] args) {
        GateRepository gateRepository = new GateRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        ParkingSpotAssignmentStrategy parkingSpotAssignmentStrategy =
                ParkingSpotAssignmentStrategyFactory.getParkingLotStrategy(ParkingSpotStrategyType.Nearest);

        TicketService ticketService= new TicketService(gateRepository,
                vehicleRepository, parkingSpotAssignmentStrategy);
        TicketController ticketController=new TicketController(ticketService);
        IssueTicketRequestDto requestDto = new IssueTicketRequestDto();
        requestDto.setGateID(123L);
        requestDto.setOperatorID(345L);
        requestDto.setOwnerName("John Doe");
        requestDto.setVehicleNumber("KAO1X111");
        IssueTicketResponseDto responseDto = ticketController.issueTicket(requestDto);
        Ticket ticket =responseDto.getTicket();
    }
}
