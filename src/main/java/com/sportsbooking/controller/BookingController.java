package com.sportsbooking.controller;

import com.sportsbooking.entity.BookingEntity;
import com.sportsbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public BookingEntity book(@RequestParam Long slotId,
                              @RequestParam String user) {
        return bookingService.bookSlot(slotId, user);
    }

    @PutMapping("/{id}/cancel")
    public BookingEntity cancel(@PathVariable Long id) {
        return bookingService.cancelBooking(id);
    }
}
