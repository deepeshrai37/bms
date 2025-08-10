package com.scaler.bookmyshowjune231.services;

import com.scaler.bookmyshowjune231.*;
import com.scaler.bookmyshowjune231.exceptions.InvalidArgumentsException;
import com.scaler.bookmyshowjune231.exceptions.SeatNotAvailableException;
import com.scaler.bookmyshowjune231.exceptions.UserNotValidException;
import com.scaler.bookmyshowjune231.models.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private SeatRepository seatRepository;
    private ShowSeatRepository showSeatRepository;
    private ShowRepository showRepository;
    private UserRepository userRepository;
    private TicketRepository ticketRepository;
    @Autowired
    public TicketService(SeatRepository seatRepository,ShowSeatRepository showSeatRepository, ShowRepository showRepository, UserRepository userRepository,TicketRepository ticketRepository){
        this.seatRepository=seatRepository;
        this.showSeatRepository=showSeatRepository;
        this.showRepository=showRepository;
        this.userRepository=userRepository;
        this.ticketRepository=ticketRepository;
    }

//    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Ticket bookTicket(List<Long> seatIds, Long userId, Long showId) throws InvalidArgumentsException, SeatNotAvailableException, UserNotValidException {
        //1.for these seat ids get the corresponding showSeats
        //2.check the status for those seats
          //2.a:All seats are available
          //3.a: lock every seat(set status to be locked)
          //4.a: Create ticket obj and return
          //2.b:some seats are not available
          //3.b: throw exception
         List<Seat> seats=seatRepository.findAllByIdIn(seatIds);

        Optional<Show> showOptional=showRepository.findById(showId);
        if(showOptional.isEmpty()){
            throw new InvalidArgumentsException(
                    "Show by: "+showId+" doesn't exist"
            );
        }
         List<ShowSeat> showSeats=showSeatRepository.findAllBySeatInAndShow(seats,showOptional.get());

        for(ShowSeat showSeat:showSeats){
            if(!showSeat.getStatus().equals(ShowSeatStatus.AVAILABLE)){
                throw new SeatNotAvailableException();
            }
        }

        List<ShowSeat> savedShowSeats=new ArrayList<>();

        for(ShowSeat showSeat: showSeats){
            showSeat.setStatus(ShowSeatStatus.LOCKED);
            showSeat.setLockedAt(new Date());
            savedShowSeats.add(showSeatRepository.save(showSeat));
        }

        Optional<User> bookedBy=userRepository.findById(userId);

        if(bookedBy.isEmpty()){
           throw new UserNotValidException(
                   "User with id: "+userId + " not found"
           );
        }

        Ticket ticket=new Ticket();
        ticket.setBookedBy(bookedBy.get());
        ticket.setStatus(TicketStatus.PROCESSING);
        ticket.setShow((showOptional.get()));
        ticket.setSeats(seats);
        ticket.setAmount(0);
        ticket.setTimeOfBooking(new Date());

        Ticket savedTicked=ticketRepository.save(ticket);


        return savedTicked;
    }
}
