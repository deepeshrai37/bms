package com.scaler.bookmyshowjune231;

import com.scaler.bookmyshowjune231.models.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Long> {
    Ticket save(Ticket ticket);
}
