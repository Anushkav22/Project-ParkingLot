package org.parkinglot.controllers;

import org.parkinglot.DTO.IssueTicketRequestDto;
import org.parkinglot.DTO.IssueTicketResponseDto;
import org.parkinglot.DTO.ResponseStatus;
import org.parkinglot.models.Ticket;
import org.parkinglot.models.Vehicle;
import org.parkinglot.services.TicketService;

public class TicketController {
    private TicketService ticketService;
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }
    public IssueTicketResponseDto issueTicket(IssueTicketRequestDto requestDto){
        IssueTicketResponseDto responseDto = new IssueTicketResponseDto();

        try{
           Ticket ticket= ticketService.issueTicket(
                   requestDto.getVehicleNumber(),
                   requestDto.getVehicleNumber(),
                   requestDto.getGateID(),
                   requestDto.getOperatorID()
           );
           responseDto.setTicket(ticket);
           responseDto.setStatus(ResponseStatus.Success);
       } catch (Exception e){
            responseDto.setStatus(ResponseStatus.Failure);
        }
        return responseDto;

    }

}
