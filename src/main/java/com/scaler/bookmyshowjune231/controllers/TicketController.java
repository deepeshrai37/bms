package com.scaler.bookmyshowjune231.controllers;

import com.scaler.bookmyshowjune231.dtos.BookTicketRequestDto;
import com.scaler.bookmyshowjune231.dtos.BookTicketResponseDto;
import com.scaler.bookmyshowjune231.exceptions.InvalidArgumentsException;
import com.scaler.bookmyshowjune231.exceptions.SeatNotAvailableException;
import com.scaler.bookmyshowjune231.exceptions.UserNotValidException;
import com.scaler.bookmyshowjune231.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class TicketController {

    private TicketService ticketService;

    @Autowired
    public TicketController(TicketService ticketService){
        this.ticketService=ticketService;
    }

    public BookTicketResponseDto bookTicket(BookTicketRequestDto bookTicketRequestDto) throws SeatNotAvailableException, UserNotValidException, InvalidArgumentsException {
            ticketService.bookTicket(bookTicketRequestDto.getSeatIds(),bookTicketRequestDto.getUserId(),bookTicketRequestDto.getShowId());
            return null;
    }
}
