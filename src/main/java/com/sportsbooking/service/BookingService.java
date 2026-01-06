package com.sportsbooking.service;

import com.sportsbooking.entity.BookingEntity;
import com.sportsbooking.entity.SlotEntity;
import com.sportsbooking.repository.BookingRepository;
import com.sportsbooking.repository.SlotRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Transactional
    public BookingEntity bookSlot(Long slotId, String user) {
        SlotEntity slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (slot.isBooked()) {
            throw new RuntimeException("Slot already booked");
        }

        slot.setBooked(true);

        BookingEntity booking = new BookingEntity();
        booking.setSlot(slot);
        booking.setUserName(user);
        booking.setStatus("BOOKED");

        return bookingRepository.save(booking);
    }

    @Transactional
    public BookingEntity cancelBooking(Long bookingId) {
        BookingEntity booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus("CANCELLED");
        booking.getSlot().setBooked(false);

        return booking;
    }
}
