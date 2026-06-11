package myshow.bookmyshow.service;

import myshow.bookmyshow.entity.Seat;
import myshow.bookmyshow.repo.SeatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingSeatService {
    @Autowired
    private SeatRepo seatRepo;
    @Transactional
    public Seat bookSeat(Long SeatId){
        Seat seat = seatRepo.findById(SeatId).orElseThrow(() -> new RuntimeException("Seat not found with this id " + SeatId));
        System.out.println(Thread.currentThread().getName()+"fetched Seat with Version"+seat.getVersion());

        if(seat.isBooked()){
            throw new RuntimeException("Seat is already is booked");
        }

        seat.setBooked(true);
        return seatRepo.save(seat);
    }
}
