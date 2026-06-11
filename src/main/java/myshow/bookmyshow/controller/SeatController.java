package myshow.bookmyshow.controller;

import jakarta.annotation.Resource;
import myshow.bookmyshow.service.OptimisticLockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SeatController {
    @Autowired
    private OptimisticLockService optimisticLockService;
    @GetMapping("/optimistic/{id}")
    private String testOptimistic(@PathVariable Long SeatID) throws InterruptedException {
        optimisticLockService.testOptimisticBooking(SeatID);
        return "It is running go check your database and console";
    }
}
