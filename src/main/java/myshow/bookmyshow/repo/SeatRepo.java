package myshow.bookmyshow.repo;

import jakarta.persistence.Id;
import myshow.bookmyshow.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SeatRepo extends JpaRepository<Seat,Long> {
}
