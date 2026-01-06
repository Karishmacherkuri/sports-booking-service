package com.sportsbooking.service;

import com.sportsbooking.entity.VenueEntity;
import com.sportsbooking.repository.VenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueService {

    @Autowired
    private VenueRepository venueRepository;

    public VenueEntity createVenue(VenueEntity venue) {
        return venueRepository.save(venue);
    }

    public List<VenueEntity> getAllVenues() {
        return venueRepository.findAll();
    }
}
