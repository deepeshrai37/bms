package com.scaler.bookmyshowjune231.dtos;

import com.scaler.bookmyshowjune231.models.Auditorium;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookTicketResponseDto {
    private int amount;
    private Long ticketId;
    private List<String> seatNumber;
    private String auditoriumName;
}
