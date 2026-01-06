package com.sportsbooking.service;
import com.sportsbooking.entity.SlotEntity;
import com.sportsbooking.entity.VenueEntity;
import com.sportsbooking.repository.SlotRepository;
import com.sportsbooking.repository.VenueRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SlotService {

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private VenueRepository venueRepository;

    public SlotEntity addSlot(Long venueId, SlotEntity slot) {
        VenueEntity venue = venueRepository.findById(venueId)
                .orElseThrow(() -> new RuntimeException("Venue not found"));
        slot.setVenue(venue);
        slot.setBooked(false);
        return slotRepository.save(slot);
    }
}
