package myshow.bookmyshow.service;

import myshow.bookmyshow.entity.Seat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OptimisticLockService {

    @Autowired
    private BookingSeatService bookingSeatService;


    public void testOptimisticBooking(Long SeatId) throws InterruptedException {

        Thread t1=new Thread(()->{
            try {

                System.out.println(Thread.currentThread().getName() + "is going to attempt to book seat");
                Seat seat = bookingSeatService.bookSeat(SeatId);
                System.out.println(Thread.currentThread().getName() + "is Success fully booked with version" + seat.getVersion());
            }catch (Exception e) {
                System.out.println(Thread.currentThread().getName()+"Failed"+e.getMessage());
            }
        });
            Thread t2 = new Thread(() -> {
                try {

                System.out.println(Thread.currentThread().getName() + "is going to attempt to book seat");
                Seat seat = bookingSeatService.bookSeat(SeatId);
                System.out.println(Thread.currentThread().getName() + "is Success fully booked with version" + seat.getVersion());
            }
                catch (Exception e) {
                    System.out.println(Thread.currentThread().getName()+"Failed"+e.getMessage());
                }
            });
            t1.start();
            t2.start();
            t1.join();
            t2.join();

    }

}
