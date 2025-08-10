package com.scaler.bookmyshowjune231;

import com.scaler.bookmyshowjune231.models.Seat;
import com.scaler.bookmyshowjune231.models.Show;
import com.scaler.bookmyshowjune231.models.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
    List<ShowSeat> findAllBySeatInAndShow(List<Seat> seats, Show show);

    ShowSeat save(ShowSeat showSeat);
}
